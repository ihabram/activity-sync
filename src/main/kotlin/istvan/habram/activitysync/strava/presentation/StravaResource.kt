package istvan.habram.activitysync.strava.presentation

import istvan.habram.activitysync.strava.application.StravaService
import istvan.habram.activitysync.strava.model.StravaWebhook
import jakarta.validation.Valid
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import org.slf4j.LoggerFactory

@Path("/strava")
@Produces(MediaType.APPLICATION_JSON)
class StravaResource(
    private val stravaService: StravaService,
) {
    @GET
    @Path("webhook")
    fun validateWebhook(
        @QueryParam("hub.mode") mode: String,
        @QueryParam("hub.challenge") challenge: String,
        @QueryParam("hub.verify_token") verify_token: String,
    ): WebhookValidationResponse {
        if (!stravaService.verifyToken(verify_token)) {
            LOG.error("Webhook validation failed")
            throw WebApplicationException(Response.Status.UNAUTHORIZED)
        }
        LOG.info("Webhook validation successful")
        return WebhookValidationResponse(challenge)
    }

    @POST
    @Path("webhook")
    fun createWebhook(@Valid stravaWebhook: StravaWebhook): Response {
        LOG.info("Webhook arrived {}", stravaWebhook)

        return Response.ok().build()
    }

    companion object {
        private val LOG = LoggerFactory.getLogger(StravaResource::class.java)
    }
}
