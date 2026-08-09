package istvan.habram.activitysync

import com.fasterxml.jackson.module.kotlin.KotlinModule
import io.dropwizard.core.Application
import io.dropwizard.core.setup.Bootstrap
import io.dropwizard.core.setup.Environment
import io.dropwizard.db.DataSourceFactory
import io.dropwizard.migrations.MigrationsBundle
import ru.vyarus.dropwizard.guice.GuiceBundle
import ru.vyarus.guicey.jdbi3.JdbiBundle

open class App : Application<Config>() {

    private val guiceBundle: GuiceBundle = GuiceBundle.builder()
        .enableAutoConfig("istvan.habram.activitysync")
        .bundles(JdbiBundle.forDatabase { configuration: Config, _ -> configuration.database })
        .build()

    override fun initialize(bootstrap: Bootstrap<Config>) {
        bootstrap.objectMapper.registerModule(KotlinModule.Builder().build())
        bootstrap.addBundle(guiceBundle)
        bootstrap.addBundle(object : MigrationsBundle<Config>() {
            override fun getDataSourceFactory(configuration: Config): DataSourceFactory = configuration.database
        })
    }

    override fun run(configuration: Config, environment: Environment) {
        // Guicey automatically manages resources and JDBI instance
    }

    fun getGuiceBundle(): GuiceBundle = guiceBundle

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            App().run(*args)
        }
    }
}
