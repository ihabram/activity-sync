package istvan.habram.activitysync.presentation

import com.fasterxml.jackson.module.kotlin.KotlinModule
import io.dropwizard.testing.junit5.DropwizardExtensionsSupport
import io.dropwizard.testing.junit5.ResourceExtension
import istvan.habram.activitysync.strava.application.StravaService
import istvan.habram.activitysync.strava.presentation.StravaResource
import jakarta.ws.rs.client.Entity
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import kotlin.test.assertEquals

@ExtendWith(DropwizardExtensionsSupport::class)
class StravaResourceTest {
    val extension = ResourceExtension.builder()
        .addResource(StravaResource(StravaService("my-secret")))
        .setMapper(io.dropwizard.jackson.Jackson.newObjectMapper().registerModule(KotlinModule.Builder().build()))
        .build()

    @Test
    fun validationTestSuccess() {
        val response = extension.target("/strava/webhook")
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
    fun validationTestFailure() {
        val response = extension.target("/strava/webhook")
            .queryParam("hub.mode", "subscribe")
            .queryParam("hub.challenge", "abc123")
            .queryParam("hub.verify_token", "not-my-secret")
            .request()
            .get()

        assertEquals(401, response.status)
    }

    @Test
    fun createWebhookTestSuccess() {
        val response = extension.target("/strava/webhook")
            .request()
            .post(Entity.json("""
                {
                    "object_type": "activity",
                    "object_id": 123456789,
                    "aspect_type": "update",
                    "updates": {"title": "Morning Run"},
                    "owner_id": 12345,
                    "subscription_id": 1,
                    "event_time": 1516126040
                }
            """.trimIndent()))

        assertEquals(200, response.status)
    }

    @Test
    fun createWebhookTestFailure() {
        val response = extension.target("/strava/webhook")
            .request()
            .post(Entity.json("{}"))

        assertEquals(400, response.status)
    }
}
