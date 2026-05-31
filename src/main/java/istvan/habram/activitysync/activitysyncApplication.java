package istvan.habram.activitysync;

import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;

public class activitysyncApplication extends Application<activitysyncConfiguration> {

    public static void main(final String[] args) throws Exception {
        new activitysyncApplication().run(args);
    }

    @Override
    public String getName() {
        return "activitysync";
    }

    @Override
    public void initialize(final Bootstrap<activitysyncConfiguration> bootstrap) {
        // TODO: application initialization
    }

    @Override
    public void run(final activitysyncConfiguration configuration,
                    final Environment environment) {
        // TODO: implement application
    }

}
