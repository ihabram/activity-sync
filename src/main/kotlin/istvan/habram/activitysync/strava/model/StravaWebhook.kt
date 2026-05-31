package istvan.habram.activitysync.strava.model

import com.fasterxml.jackson.annotation.JsonProperty

data class StravaWebhook (
    @field:JsonProperty("object_type")
    val objectType: ObjectType,
    @field:JsonProperty("object_id")
    val objectId: Long,
    @field:JsonProperty("aspect_type")
    val aspectType: AspectType,
    @field:JsonProperty("updates")
    val updates: HashMap<String, String>,
    @field:JsonProperty("owner_id")
    val ownerId: Long,
    @field:JsonProperty("subscription_id")
    val subscriptionId: Int,
    @field:JsonProperty("event_time")
    val eventTime: Long
)
