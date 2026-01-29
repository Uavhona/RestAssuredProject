package basic;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Testimonials {

    static String baseUrl = "https://www.ndosiautomation.co.za";
    static String token;
    static String testimonialId;

    @Test(priority = 1)
    public void loginUserTest() {

        String path = "/API/login";
        String payload = "{\n" +
                "  \"email\": \"user_1768731358725_2567@example.com\",\n" +
                "  \"password\": \"SecurePass123!\"\n" +
                "}";

        Response responseBody = RestAssured.given()
                .baseUri(baseUrl)
                .basePath(path)
                .header("Content-Type", "application/json")
                .body(payload)
                .log().all()
                .post().prettyPeek();
        token = responseBody.jsonPath().getString("data.token");
        int actualStatusCode = responseBody.getStatusCode();
        Assert.assertEquals(actualStatusCode, 200, "Status code should be 200");


    }

    // 🧪 Create testimonial
    @Test(priority = 2)
    public void createTestimonial() {

        String path = "/API/testimonials";

        String payload = "{\n" +
                "  \"title\": \"Great Service!\",\n" +
                "  \"content\": \"This is my testimonial content describing the excellent service I received.\",\n" +
                "  \"rating\": 5,\n" +
                "  \"isPublic\": true\n" +
                "}";

        Response response = RestAssured.given()
                .baseUri(baseUrl)
                .basePath(path)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + token)
                .body(payload)
                .post()
                .prettyPeek();

        testimonialId = response.jsonPath().getString("data.Id");

        int actualStatusCode = response.getStatusCode();
        Assert.assertEquals(actualStatusCode, 201, "Testimonial not created");
    }

    @Test(priority = 3)
    public void getTestimonial() {
        String path = "/API/my-testimonials";

        Response responseBody = RestAssured.given()
                .baseUri(baseUrl)
                .basePath(path)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + token)
                .log().all()
                .get()
                .prettyPeek();

        int actualStatusCode = responseBody.getStatusCode();
        Assert.assertEquals(actualStatusCode, 200, "Status code should be 200");
    }

    @Test(priority = 4)
    public void UpdateUserTestimonial() {
        String path = "/API/testimonials/" + testimonialId;
        String payload = "{\n" +
                "  \"content\": \"Updated testimonial content\",\n" +
                "  \"rating\": 4\n" +
                "}";

        Response response = RestAssured.given()
                .baseUri(baseUrl)
                .basePath(path)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + token)
                .body(payload)
                .log().all()
                .put()
                .prettyPeek();


        int actualStatusCode = response.getStatusCode();
        Assert.assertEquals(actualStatusCode, 200, "Status code should be 200");
    }

    @Test(priority = 5)
    public void deleteTestimonial() {
        String path = "/API/testimonials/" +testimonialId;
        Response responseBody = RestAssured.given()
                .baseUri(baseUrl)
                .basePath(path)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + token)
                .log().all()
                .delete()
                .prettyPeek();
        int actualStatusCode = responseBody.getStatusCode();
        Assert.assertEquals(actualStatusCode, 200, "Status cose should be 200");
    }

}
