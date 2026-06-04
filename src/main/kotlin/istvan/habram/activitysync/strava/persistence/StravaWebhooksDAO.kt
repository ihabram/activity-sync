package istvan.habram.activitysync.strava.persistence

import org.jdbi.v3.sqlobject.customizer.Bind
import org.jdbi.v3.sqlobject.statement.SqlUpdate
import java.sql.Time
import java.util.*

interface StravaWebhooksDAO {
    @SqlUpdate(
        """
            INSERT INTO strava_webhooks(
            id,
            activity_id,
            activity_time,
            updated_title,
            verified
            )
            VALUES (
            :id,
            :activity_id,
            :activity_time,
            :updated_title,
            :verified
            )
        """
    )
    fun insert(
        @Bind("id") id: UUID,
        @Bind("activityId") activityId: Long,
        @Bind("activity_time") activity_time: Time,
        @Bind("updated_title") updated_title: String,
        @Bind("verified") verified: Boolean
    )
}
