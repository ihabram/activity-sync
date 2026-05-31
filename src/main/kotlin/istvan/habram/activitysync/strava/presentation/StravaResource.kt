package istvan.habram.activitysync.strava.presentation

import istvan.habram.activitysync.strava.application.StravaService
import jakarta.ws.rs.GET
import jakarta.ws.rs.POST
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.QueryParam
import jakarta.ws.rs.WebApplicationException
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response

@Path("/strava")
@Produces(MediaType.APPLICATION_JSON)
class StravaResource(
    private val stravaService: StravaService,
) {
    @GET
    @Path("validateWebhook")
    fun validateWebhook(
        @QueryParam("hub.mode") mode: String,
        @QueryParam("hub.challenge") challenge: String,
        @QueryParam("hub.verify_token") verify_token: String,
    ): WebhookValidationResponse {
        if (!stravaService.verifyToken(verify_token))
            throw WebApplicationException(Response.Status.UNAUTHORIZED)
        return WebhookValidationResponse(challenge)
    }

    @POST
    fun createWebhook() {

    }
}
