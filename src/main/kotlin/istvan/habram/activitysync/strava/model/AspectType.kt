package istvan.habram.activitysync.strava.model

import com.fasterxml.jackson.annotation.JsonProperty

enum class AspectType {
    @JsonProperty("create")
    CREATE,

    @JsonProperty("update")
    UPDATE,

    @JsonProperty("delete")
    DELETE,
}
