package com.thevelvetorchid.app

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import net.openid.appauth.AuthorizationException
import net.openid.appauth.AuthorizationResponse

class MainActivity : ComponentActivity() {
    private lateinit var auth: KeycloakAuth
    private var authStatus by mutableStateOf("Not signed in")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        auth = KeycloakAuth(this)
        authStatus = if (auth.isSignedIn()) "Signed in" else "Not signed in"
        setContent {
            App(
                authStatus = authStatus,
                onSignIn = { beginSignIn() },
                onSignOut = {
                    auth.signOut()
                    authStatus = "Not signed in"
                }
            )
        }
        if (auth.isSignedIn()) {
            auth.refreshIfPossible { valid ->
                runOnUiThread { authStatus = if (valid) "Signed in" else "Session expired · sign in again" }
            }
        }
    }

    private fun beginSignIn() {
        auth.startAuthorization { intent, error ->
            runOnUiThread {
                if (error != null || intent == null) {
                    authStatus = "Sign-in unavailable: ${error?.message ?: "Keycloak did not respond"}"
                } else {
                    startActivityForResult(intent, KeycloakAuth.REQUEST_CODE)
                }
            }
        }
    }

    @Deprecated("AppAuth response is delivered through the activity result")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode != KeycloakAuth.REQUEST_CODE) return
        val response = AuthorizationResponse.fromIntent(data ?: Intent())
        val error = AuthorizationException.fromIntent(data ?: Intent())
        auth.exchangeAuthorizationResponse(response, error) { success, message ->
            runOnUiThread { authStatus = if (success) "Signed in" else message }
        }
    }

    override fun onDestroy() {
        if (::auth.isInitialized) auth.dispose()
        super.onDestroy()
    }
}
