package com.thevelvetorchid.app.navigation

sealed interface DeepLinkDestination {
    data class Product(val slug: String) : DeepLinkDestination
    data class Offer(val slug: String) : DeepLinkDestination
    data object Appointment : DeepLinkDestination
    data object Clinic : DeepLinkDestination
}

/**
 * Accepts only HTTPS links on the clinic's verified web domain.
 * Patient identifiers, tokens and arbitrary external URLs are deliberately not accepted.
 */
fun parseClinicDeepLink(rawUrl: String): DeepLinkDestination? {
    val value = rawUrl.trim()
    if (!value.startsWith("https://", ignoreCase = true)) return null

    val withoutScheme = value.substringAfter("://")
    val authority = withoutScheme.substringBefore('/').substringBefore('?').substringBefore('#')
        .lowercase()
    if (authority != "thevelvetorchidclinic.com" &&
        authority != "www.thevelvetorchidclinic.com"
    ) return null

    val path = withoutScheme.substringAfter('/', "")
        .substringBefore('?')
        .substringBefore('#')
        .trim('/')
    val segments = path.split('/').filter { it.isNotBlank() }
    if (segments.isEmpty()) return DeepLinkDestination.Clinic

    return when (segments.first()) {
        "product" -> segments.getOrNull(1)
            ?.takeIf(::isSafeSlug)
            ?.let(DeepLinkDestination::Product)
        "offer" -> segments.getOrNull(1)
            ?.takeIf(::isSafeSlug)
            ?.let(DeepLinkDestination::Offer)
        "appointment" -> if (segments.size == 1) DeepLinkDestination.Appointment else null
        "clinic" -> if (segments.size == 1) DeepLinkDestination.Clinic else null
        else -> null
    }
}

private fun isSafeSlug(value: String): Boolean =
    value.length in 1..100 && value.all { it.isLetterOrDigit() || it == '-' }
