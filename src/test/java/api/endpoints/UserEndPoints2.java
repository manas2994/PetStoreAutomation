package api.endpoints;

import static io.restassured.RestAssured.*;

import java.util.ResourceBundle;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import api.payload.User;
import groovy.util.logging.Log;
import io.restassured.response.Response;
import io.restassured.http.ContentType;

public class UserEndPoints2 {

	
	static ResourceBundle  getURL(){
		  ResourceBundle routes= ResourceBundle.getBundle("Routes");//load propertu file
		  return routes;
	  }
	public static Response createUser(User payload) {
     String  post_url = getURL().getString("post_url");
		
	
		Response response = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				.log().all()
				.when()
				.post(post_url);

		return response;
	}

	public static Response readUser(String username) {
		String  get_url = getURL().getString("get_url");
		Response response = given()
				.contentType(ContentType.JSON).accept(ContentType.JSON)
				.pathParam("username", username)
				.log().all()
				.when().get(get_url);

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
		String  update_url = getURL().getString("update_url");
		Response response =given()
	            .contentType(ContentType.JSON)
	            .accept(ContentType.JSON)
	            .pathParam("username", username)
	            .body(payload) // ✅ This line is critical
	            .log().body()  // ✅ Helps verify the JSON is being sent
	    .when()
	            .put(update_url);
                  
		
		return response;
	}
	public static Response deleteUser(String username) {
		String  delete_url = getURL().getString("delete_url");
		Response response = given()
	            .pathParam("username", username)
	            .when()
	            .delete(delete_url);

		return response;
	}
}