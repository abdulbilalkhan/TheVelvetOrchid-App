package com.thevelvetorchid.app

import android.content.Context
import android.net.Uri
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import net.openid.appauth.AuthorizationRequest
import net.openid.appauth.AuthorizationService
import net.openid.appauth.AuthorizationServiceConfiguration
import net.openid.appauth.AuthorizationException
import net.openid.appauth.AuthorizationResponse
import net.openid.appauth.ResponseTypeValues
import net.openid.appauth.TokenRequest
import net.openid.appauth.TokenResponse

/**
 * Android local-development OAuth client.
 * Uses Authorization Code + PKCE via the system browser and encrypted token storage.
 * Never accepts or stores a user's Keycloak password.
 */
class KeycloakAuth(context: Context) {
    companion object {
        const val REQUEST_CODE = 7101
        const val ISSUER = "http://10.0.2.2:8081/realms/velvet-orchid-test"
        const val CLIENT_ID = "velvet-orchid-customer"
        const val REDIRECT_URI = "com.thevelvetorchid.app:/oauth2redirect"
    }

    private val appContext = context.applicationContext
    private val service = AuthorizationService(context)
    private val prefs by lazy {
        val masterKey = MasterKey.Builder(appContext)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
        EncryptedSharedPreferences.create(
            appContext,
            "velvet_orchid_auth",
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    fun isSignedIn(): Boolean = !prefs.getString("access_token", null).isNullOrBlank()

    fun startAuthorization(onReady: (android.content.Intent?, Exception?) -> Unit) {
        AuthorizationServiceConfiguration.fetchFromIssuer(Uri.parse(ISSUER)) { config, error ->
            if (error != null || config == null) {
                onReady(null, error ?: IllegalStateException("Unable to load Keycloak configuration"))
                return@fetchFromIssuer
            }
            val request = AuthorizationRequest.Builder(
                config,
                CLIENT_ID,
                ResponseTypeValues.CODE,
                Uri.parse(REDIRECT_URI)
            ).setScopes("openid", "profile", "email", "roles")
                .build()
            onReady(service.getAuthorizationRequestIntent(request), null)
        }
    }

    fun exchangeAuthorizationResponse(
        response: AuthorizationResponse?,
        error: AuthorizationException?,
        onComplete: (Boolean, String) -> Unit
    ) {
        if (error != null || response == null) {
            onComplete(false, error?.errorDescription ?: "Sign-in was cancelled")
            return
        }
        service.performTokenRequest(response.createTokenExchangeRequest()) { token, tokenError ->
            if (tokenError != null || token == null || token.accessToken.isNullOrBlank()) {
                onComplete(false, tokenError?.errorDescription ?: "Token exchange failed")
                return@performTokenRequest
            }
            saveTokens(token)
            onComplete(true, "Signed in")
        }
    }

    fun accessToken(): String? = prefs.getString("access_token", null)

    fun refreshIfPossible(onComplete: (Boolean) -> Unit) {
        val refresh = prefs.getString("refresh_token", null)
        if (refresh.isNullOrBlank()) {
            onComplete(false)
            return
        }
        AuthorizationServiceConfiguration.fetchFromIssuer(Uri.parse(ISSUER)) { config, configError ->
            if (configError != null || config == null) {
                onComplete(false)
                return@fetchFromIssuer
            }
            val request = TokenRequest.Builder(config, CLIENT_ID)
                .setGrantType("refresh_token")
                .setRefreshToken(refresh)
                .build()
            service.performTokenRequest(request) { token, tokenError ->
                if (tokenError != null || token == null || token.accessToken.isNullOrBlank()) {
                    clear()
                    onComplete(false)
                } else {
                    saveTokens(token)
                    onComplete(true)
                }
            }
        }
    }

    fun signOut() = clear()

    fun dispose() = service.dispose()

    private fun saveTokens(token: TokenResponse) {
        prefs.edit()
            .putString("access_token", token.accessToken)
            .putString("refresh_token", token.refreshToken ?: prefs.getString("refresh_token", null))
            .putLong("expires_at", token.accessTokenExpirationTime ?: 0L)
            .apply()
    }

    private fun clear() {
        prefs.edit().clear().apply()
    }
}
