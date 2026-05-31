package istvan.habram.activitysync.strava.application

class StravaService(private val stravaVerifyToken: String) {
    fun verifyToken(token: String): Boolean {
        return token == stravaVerifyToken
    }
}
