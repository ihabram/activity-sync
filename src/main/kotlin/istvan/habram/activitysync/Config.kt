package istvan.habram.activitysync

import com.fasterxml.jackson.annotation.JsonProperty
import io.dropwizard.core.Configuration

class Config : Configuration() {
    @JsonProperty("strava-verify-token")
    var stravaVerifyToken: String = ""
}
