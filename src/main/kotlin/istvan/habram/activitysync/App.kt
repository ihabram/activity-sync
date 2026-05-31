package istvan.habram.activitysync

import com.fasterxml.jackson.module.kotlin.KotlinModule
import io.dropwizard.core.Application
import io.dropwizard.core.setup.Bootstrap
import io.dropwizard.core.setup.Environment
import istvan.habram.activitysync.strava.application.StravaService
import istvan.habram.activitysync.strava.presentation.StravaResource

class App : Application<Config>() {
    override fun initialize(bootstrap: Bootstrap<Config>) {
        bootstrap.objectMapper.registerModule(KotlinModule.Builder().build())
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
