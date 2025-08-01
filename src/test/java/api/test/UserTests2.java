package api.test;

import org.apache.logging.log4j.LogManager;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import com.github.javafaker.Faker;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2;
import api.payload.User;

public class UserTests2 {

    Faker faker;
    User userPayload;
    public Logger logger;
    @BeforeClass
    void setupData() {
        faker = new Faker();
        userPayload = new User();

        userPayload.setId(faker.idNumber().hashCode());
        userPayload.setUsername(faker.name().username()); // ✅ You MUST set this
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setPassword(faker.internet().password(5, 100));
        userPayload.setPhone(faker.phoneNumber().cellPhone());
        userPayload.setEmail(faker.internet().emailAddress());
        
        
        logger=(Logger) LogManager.getLogger(this.getClass());
        
    }

    @Test(priority = 1)
    public void testPostUser() {
    	
    	logger.info("*************** Creating User**************");
        Response response = UserEndPoints2.createUser(userPayload);
        response.then().log().all(); // ✅ No casting needed
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("*************** User is Created **************");
        System.out.println(userPayload.getUsername());
    }

	
    @Test(priority = 2)
    public void testGetUser() throws InterruptedException {
        Thread.sleep(2000); // wait 2 seconds before making GET request
        logger.info("*************** Reading User**************");
        Response response = UserEndPoints2.readUser(this.userPayload.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
    }
	

	
	  @Test(priority = 3)
	  public void testUpdateUser() {
		  
		  logger.info("*************** Updating User**************");
	      userPayload.setFirstName(faker.name().firstName());
	      userPayload.setLastName(faker.name().lastName());

	      System.out.println("Updating user: " + userPayload.getUsername());

	      Response response = UserEndPoints2.updateUser(userPayload.getUsername(), userPayload);
	      response.then().log().all();  // ✅ log full response

	      Assert.assertEquals(response.getStatusCode(), 200);
	      logger.info("***************User Updated**************");
	  }
  
  
	  @Test(priority = 4)
	  public void testDeleteUser() {
	      Response response = UserEndPoints2.deleteUser(userPayload.getUsername());
	      response.then().log().all();
	      Assert.assertEquals(response.getStatusCode(), 200);
	  }
	  
		/*
		 * @Test(priority=5) public void jsonSchemaValidation() {
		 * 
		 * String username=userPayload.getUsername(); given()
		 * .baseUri("https://petstore.swagger.io/v2") .when() .get("/user/"+username)
		 * 
		 * .then() .assertThat() .statusCode(200)
		 * .assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath(
		 * "PetStoreSchema.json")); }
		 */
  
  }
 
