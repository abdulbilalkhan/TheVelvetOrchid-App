package com.thevelvetorchid.app.navigation

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class DeepLinkDestinationTest {
    @Test
    fun parsesProductLinkOnClinicDomain() {
        assertEquals(
            DeepLinkDestination.Product("gentle-cleanser"),
            parseClinicDeepLink("https://www.thevelvetorchidclinic.com/product/gentle-cleanser")
        )
    }

    @Test
    fun parsesAppointmentLink() {
        assertEquals(
            DeepLinkDestination.Appointment,
            parseClinicDeepLink("https://thevelvetorchidclinic.com/appointment")
        )
    }

    @Test
    fun rejectsUntrustedDomainsAndInsecureSchemes() {
        assertNull(parseClinicDeepLink("https://evil.example/product/item"))
        assertNull(parseClinicDeepLink("http://thevelvetorchidclinic.com/product/item"))
    }

    @Test
    fun rejectsUnsafeSlugsAndUnknownRoutes() {
        assertNull(parseClinicDeepLink("https://thevelvetorchidclinic.com/product/%2e%2e"))
        assertNull(parseClinicDeepLink("https://thevelvetorchidclinic.com/admin"))
    }
}
