package api.endpoints;

import static io.restassured.RestAssured.*;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import api.payload.User;
import groovy.util.logging.Log;
import io.restassured.response.Response;
import io.restassured.http.ContentType;

public class UserEndPoints {

	public static Response createUser(User payload) {

		Response response = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				.log().all()
				.when()
				.post(Routes.post_url);

		return response;
	}

	public static Response readUser(String username) {

		Response response = given()
				.contentType(ContentType.JSON).accept(ContentType.JSON)
				.pathParam("username", username)
				.log().all()
				.when().get(Routes.get_url);

		return response;
	}

	/*
	 * public static Response readUser(String username, User payload){
	 * 
	 * Response response= given() .contentType(ContentType.JSON)
	 * .accept(ContentType.JSON) .pathParam("username", username) .when()
	 * .get(Routes.get_url);
	 * 
	 * return response; } }
	 */
	public static Response updateUser(String username,User payload) {

		Response response =given()
	            .contentType(ContentType.JSON)
	            .accept(ContentType.JSON)
	            .pathParam("username", username)
	            .body(payload) // ✅ This line is critical
	            .log().body()  // ✅ Helps verify the JSON is being sent
	    .when()
	            .put(Routes.update_url);
                  
		
		return response;
	}
	public static Response deleteUser(String username) {

		Response response = given()
	            .pathParam("username", username)
	            .when()
	            .delete(Routes.delete_url);

		return response;
	}
}