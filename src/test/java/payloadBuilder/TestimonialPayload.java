package payloadBuilder;

import com.fasterxml.jackson.databind.util.JSONPObject;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

public class TestimonialPayload {

    public static  JSONObject loginUserPayload(String email, String password) {
        JSONObject loginUser = new JSONObject();
        loginUser.put("email", email);
        loginUser.put("password", password);
        System.out.println(loginUser);
        return loginUser;
    }

    public  static JSONObject CreateTestimonialPayload (String title, String content, int rating, Boolean  isPublic) {
        JSONObject createTestimonial = new JSONObject();
        createTestimonial.put("title", title);
        createTestimonial.put("content", content);
        createTestimonial.put("rating", rating);
        createTestimonial.containsValue(isPublic);
        return createTestimonial;
    }


    public  static JSONObject updateTestimonialPayload (String title, String content, int rating, Boolean  isPublic) {
        JSONObject createTestimonial = new JSONObject();
        createTestimonial.put("title", title);
        createTestimonial.put("content", content);
        createTestimonial.put("rating", rating);
        createTestimonial.containsValue(isPublic);
        return createTestimonial;
    }


}
