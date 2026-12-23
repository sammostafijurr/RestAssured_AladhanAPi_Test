import org.junit.Test;
import uti.Baseuri;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AlAdhanSmokeTest {
    @Test public void prayerMethodsIncludeCalculationParameters() {
        given().get(Baseuri.TimeMethod).then().statusCode(200)
            .body("code", equalTo(200))
            .body("data.MWL.name", not(isEmptyOrNullString()))
            .body("data.MWL.params.Fajr", notNullValue());
    }
    @Test public void timingsIncludeSunriseAndSunset() {
        given().queryParam("city", "Dhaka").queryParam("country", "Bangladesh")
            .get("https://api.aladhan.com/v1/timingsByCity/01-01-2025")
            .then().statusCode(200).body("code", equalTo(200))
            .body("data.timings.Sunrise", matchesPattern("[0-9]{2}:[0-9]{2}"))
            .body("data.timings.Sunset", matchesPattern("[0-9]{2}:[0-9]{2}"));
    }
}
