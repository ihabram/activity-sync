package istvan.habram.activitysync.presentation

import io.dropwizard.testing.junit5.DropwizardExtensionsSupport
import io.dropwizard.testing.junit5.ResourceExtension
import istvan.habram.activitysync.strava.application.StravaService
import istvan.habram.activitysync.strava.presentation.StravaResource
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import kotlin.test.assertEquals

@ExtendWith(DropwizardExtensionsSupport::class)
class StravaResourceTest {
    val extension = ResourceExtension.builder()
        .addResource(StravaResource(StravaService("my-secret")))
        .build()

    @Test
    fun testValidationSuccess() {
        val response = extension.target("/strava/validateWebhook")
            .queryParam("hub.mode", "subscribe")
            .queryParam("hub.challenge", "abc123")
            .queryParam("hub.verify_token", "my-secret")
            .request()
            .get()

        assertEquals(200, response.status)
        val body = response.readEntity(Map::class.java)
        assertEquals("abc123", body["hub.challenge"])
    }

    @Test
    fun testValidationFailure() {
        val response = extension.target("/strava/validateWebhook")
            .queryParam("hub.mode", "subscribe")
            .queryParam("hub.challenge", "abc123")
            .queryParam("hub.verify_token", "not-my-secret")
            .request()
            .get()

        assertEquals(401, response.status)
    }
}
