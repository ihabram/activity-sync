package istvan.habram.activitysync

import ru.vyarus.dropwizard.guice.GuiceBundle

class TestApp: App(), GuiceBundleProvider {
    override fun provide(): GuiceBundle {
        return getGuiceBundle()
    }
}
