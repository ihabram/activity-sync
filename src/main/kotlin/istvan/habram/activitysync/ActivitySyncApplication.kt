package istvan.habram.activitysync

import io.dropwizard.core.Application
import io.dropwizard.core.setup.Bootstrap
import io.dropwizard.core.setup.Environment

class ActivitySyncApplication : Application<ActivitySyncConfiguration>() {
    override fun initialize(bootstrap: Bootstrap<ActivitySyncConfiguration>) {
    }

    override fun run(configuration: ActivitySyncConfiguration, environment: Environment) {
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            ActivitySyncApplication().run(*args)
        }
    }
}
