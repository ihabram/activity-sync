package istvan.habram.activitysync

import io.dropwizard.core.Application
import io.dropwizard.core.setup.Bootstrap
import io.dropwizard.core.setup.Environment

class App : Application<Config>() {
    override fun initialize(bootstrap: Bootstrap<Config>) {
    }

    override fun run(configuration: Config, environment: Environment) {
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            App().run(*args)
        }
    }
}
