import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestAssured {

        String token;

        @BeforeClass
        public void getToken() {
                System.out.println("Generate Token");
                String requestBody = "{\n" + //
                                " \"username\": \"admin\",\n" + //
                                " \"password\": \"password123\"\n" + //
                                "}";
                Response response = given()
                                .baseUri("https://restful-booker.herokuapp.com/auth")
                                .header("Content-Type", "application/json")
                                .body(requestBody)
                                .when()
                                .post();
                token = response.jsonPath().getString("token");
                System.out.println(token);
        }

        @Test
        public void getBookingIds() {
                given()

                                .baseUri("https://restful-booker.herokuapp.com/booking")
                                .header("Content-Type", "application/json")
                                .when()
                                .get()
                                .then()
                                .log().all()
                                .statusCode(200);
        }

        @Test
        public void getBooking() {
                given()

                                .baseUri("https://restful-booker.herokuapp.com/booking/3")
                                .header("Accept", "application/json")
                                .when()
                                .get()
                                .then()
                                .log().all()
                                .statusCode(200);
        }

        @Test
        public void createBooking() {
                String requestBody = "{\n" + //
                                " \"firstname\" : \"Wawan\",\n" + //
                                " \"lastname\" : \"Prastyo\",\n" + // "
                                " \"totalprice\" : 1000,\n" + //
                                " \"depositpaid\" : true,\n" + // "
                                " \"bookingdates\" : {\n" + //
                                " \"checkin\" : \"2018-01-01\",\n" + //
                                " \"checkout\" : \"2019-01-01\"\n" + //
                                " },\n" + //
                                " \"additionalneeds\" : \"Breakfast\"\n" + //
                                "}";
                Response response = (Response) given()
                                .baseUri("https://restful-booker.herokuapp.com/booking")
                                .header("Content-Type", "application/json")
                                .header("Accept", "application/json")
                                .header("Cookie", "token=" + token)
                                .body(requestBody)
                                .log().all()
                                .when()
                                .post();

                System.out.println(response.asPrettyString());
                Assert.assertEquals(response.getStatusCode(), 200);
                Assert.assertEquals(response.jsonPath().getString("booking.firstname"),
                                "Wawan");
                Assert.assertEquals(response.jsonPath().getString("booking.lastname"),
                                "Prastyo");

        }

        @Test
        // masih error
        public void Updatebooking() {
                String requestBody = "{\n" + //
                                "    \"firstname\" : \"Alfi\",\n" + //
                                "    \"lastname\" : \"Yandi\",\n" + // "
                                "    \"totalprice\" : 1000,\n" + //
                                "    \"depositpaid\" : true,\n" + // "
                                "    \"bookingdates\" : {\n" + //
                                "        \"checkin\" : \"2025-01-09\",\n" + //
                                "        \"checkout\" : \"2025-01-15\"\n" + //
                                "    },\n" + //
                                "    \"additionalneeds\" : \"Lunch\"\n" + //
                                "}";
                Response response = (Response) given()
                                .baseUri("https://restful-booker.herokuapp.com/booking/198")
                                .header("Content-Type", "application/json")
                                .header("Accept", "application/json")
                                .header("Cookie", "token=" + token)
                                .body(requestBody)
                                .log().all()
                                .when()
                                .put();
                System.out.println(response.asPrettyString());
                Assert.assertEquals(response.getStatusCode(), 200);
                Assert.assertEquals(response.jsonPath().getString("firstname"), "Alfi");
                Assert.assertEquals(response.jsonPath().getString("lastname"), "Yandi");

        }

        @Test
        // masih error
        public void Partialupdatebooking() {
                String requestBody = "{\n" +
                                " \"firstname\" : \"Wawan\",\n" +
                                " \"lastname\" : \"Prastyo\"\n" +
                                "}";
                Response response = given()
                                .baseUri("https://restful-booker.herokuapp.com/booking/198")
                                .header("Content-Type", "application/json")
                                .header("Accept", "application/json")
                                .header("Cookie", "token=" + token)
                                .body(requestBody)
                                .log().all()
                                .when()
                                .patch();

                System.out.println(response.asPrettyString());
                Assert.assertEquals(response.getStatusCode(), 200);
                Assert.assertEquals(response.jsonPath().getString("firstname"),
                                "Wawan");
                Assert.assertEquals(response.jsonPath().getString("lastname"),
                                "Prastyo");
        }

        @Test
        public void deleteBooking() {
                Response response = (Response) given()
                                .baseUri("https://restful-booker.herokuapp.com/booking/198")
                                .header("Content-Type", "application/json")
                                .header("Cookie", "token=" + token)
                                .when()
                                .delete();
                System.out.println(response.asPrettyString());
                Assert.assertEquals(response.getStatusCode(), 201);
        }

        @Test
        public void pingCheck() {
                Response response = given()
                                .baseUri("https://restful-booker.herokuapp.com/ping")
                                .when()
                                .get();
                System.out.println(response.asPrettyString());
                Assert.assertEquals(response.getStatusCode(), 201);
        }

}
