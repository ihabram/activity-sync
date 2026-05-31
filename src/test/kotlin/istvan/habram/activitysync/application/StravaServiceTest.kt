package istvan.habram.activitysync.application

import istvan.habram.activitysync.strava.application.StravaService
import org.junit.jupiter.api.TestInstance
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.Arguments.arguments
import org.junit.jupiter.params.provider.MethodSource
import kotlin.test.assertEquals

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class StravaServiceTest {
    val service = StravaService("validTokenFooBar")

    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("verifyTokenTestData")
    fun verifyTokenTest(
        description: String,
        token: String,
        expectedResult: Boolean,
    ) {
        val actual = service.verifyToken(token)

        assertEquals(expectedResult, actual)
    }

    private fun verifyTokenTestData(): List<Arguments> =
        listOf(
            arguments(
                "Token is valid",
                "validTokenFooBar",
                true,
            ),
            arguments(
                "Token is invalid",
                "invalidTokenFooBar",
                false,
            )
        )
}
