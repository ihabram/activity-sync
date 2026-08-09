package istvan.habram.activitysync

import ru.vyarus.dropwizard.guice.GuiceBundle

interface GuiceBundleProvider {
    fun provide(): GuiceBundle
}
