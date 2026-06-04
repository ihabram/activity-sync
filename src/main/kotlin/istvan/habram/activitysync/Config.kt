package istvan.habram.activitysync

import com.fasterxml.jackson.annotation.JsonProperty
import io.dropwizard.core.Configuration
import io.dropwizard.db.DataSourceFactory
import jakarta.validation.Valid
import jakarta.validation.constraints.NotNull

class Config : Configuration() {
    @JsonProperty("strava-verify-token")
    var stravaVerifyToken: String = ""

    @Valid
    @NotNull
    @JsonProperty("database")
    val database: DataSourceFactory = DataSourceFactory()
}
