package istvan.habram.activitysync.strava.application

import jakarta.inject.Singleton

@Singleton
class StravaService(private val stravaVerifyToken: String) {
    fun verifyToken(token: String): Boolean {
        return token == stravaVerifyToken
    }
}
