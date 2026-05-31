package istvan.habram.activitysync

import io.dropwizard.core.Application
import io.dropwizard.core.setup.Bootstrap
import io.dropwizard.core.setup.Environment
import istvan.habram.activitysync.strava.application.StravaService
import istvan.habram.activitysync.strava.presentation.StravaResource

class App : Application<Config>() {
    override fun initialize(bootstrap: Bootstrap<Config>) {
    }

    override fun run(configuration: Config, environment: Environment) {
        val stravaService = StravaService(configuration.stravaVerifyToken)
        val stravaResource = StravaResource(stravaService)
        environment.jersey().register(stravaResource)
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            App().run(*args)
        }
    }
}
