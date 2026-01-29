package requestBuilder;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static common.BaseUrl.baseUrl;
import static payloadBuilder.TestimonialPayload.*;

public class NdosiRequestBuilder {

    static String authToken;
    static String   testimonialId;

    public static Response loginUserResponse(String email,String password) {
        Response response = RestAssured.given()
                .baseUri(baseUrl)
                .basePath("/API/login")
                .contentType(ContentType.JSON)
                .log().all()
                .body(loginUserPayload(email,password))
                .post()
                .then()
                .extract().response();
        authToken= response.jsonPath().getString("data.token");
        return response;




    }
    public static Response createTestimonialResponse()
    {
        Response response =RestAssured.given()
                .baseUri(baseUrl)
                .basePath("/API/testimonials")
                .header("Authorization", "Bearer " + authToken)
               // .header("Authorization","Bearer" +authToken)
                .contentType(ContentType.JSON)
                .log().all()
                .body( CreateTestimonialPayload("Testimonial3","This is the best cohort ",3,true))
                .post()
                .then()
                .extract().response();
        testimonialId = response.jsonPath().getString("data.Id");

        return response;
    }
    public static Response UpdateTestimonialResponse()
    {

        return RestAssured.given()
                .baseUri(baseUrl)
                .basePath ("/API/testimonials/" + testimonialId)
                .header("Authorization", "Bearer " + authToken)
                .contentType(ContentType.JSON)
                .log().all()
                .body(updateTestimonialPayload("Testimonial7","wonderful co ",5,true))
                .put()
                .then()
                .extract().response();
    }

    public static Response retrieveTestimonialResponse()
    {

        return RestAssured.given()
                .baseUri(baseUrl)
                .basePath ("/API/testimonials/")
                .header("Authorization", "Bearer " + authToken)
                .contentType(ContentType.JSON)
                .log().all()
                .get()
                .then()
                .extract().response();
    }

    public static Response removeTestimonialResponse()
    {

        return RestAssured.given()
                .baseUri(baseUrl)
                .basePath ("/API/testimonials/" + testimonialId)
                .header("Authorization", "Bearer " + authToken)
                .contentType(ContentType.JSON)
                .log().all()
                .delete()
                .then()
                .extract().response();
    }
}
