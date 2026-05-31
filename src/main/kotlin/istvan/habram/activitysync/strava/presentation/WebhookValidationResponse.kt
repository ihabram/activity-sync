package istvan.habram.activitysync.strava.presentation

import com.fasterxml.jackson.annotation.JsonProperty

data class WebhookValidationResponse(
    @field:JsonProperty("hub.challenge")
    val challenge: String,
)
