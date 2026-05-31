package istvan.habram.activitysync.strava.model

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotNull

data class StravaWebhook(
    @field:NotNull
    @field:JsonProperty("object_type")
    val objectType: ObjectType,
    @field:NotNull
    @field:JsonProperty("object_id")
    val objectId: Long,
    @field:NotNull
    @field:JsonProperty("aspect_type")
    val aspectType: AspectType,
    @field:NotNull
    @field:JsonProperty("updates")
    val updates: HashMap<String, String>,
    @field:NotNull
    @field:JsonProperty("owner_id")
    val ownerId: Long,
    @field:NotNull
    @field:JsonProperty("subscription_id")
    val subscriptionId: Int,
    @field:NotNull
    @field:JsonProperty("event_time")
    val eventTime: Long
)
