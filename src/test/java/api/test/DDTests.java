 package api.test;

import java.util.logging.Logger;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;

public class DDTests {
	
	public Logger logger;
	@Test(priority=1,dataProvider="Data",dataProviderClass=DataProviders.class)
	public void testPostuser(String userID,String userName,String fname,String lname,String useremail,String pwd,String ph)
	{
	 User userPayload=new User();
	 
	  userPayload.setId(Integer.parseInt(userID));
      userPayload.setUsername(userName); // ✅ You MUST set this
      userPayload.setFirstName(fname);
      userPayload.setLastName(lname);
      userPayload.setPassword(pwd);
      userPayload.setPhone(ph);
      userPayload.setEmail(useremail);
      
      Response response=UserEndPoints.createUser(userPayload);
      Assert.assertEquals(response.getStatusCode(), 200);
  }
	
	@Test(priority=2,dataProvider="UserNames",dataProviderClass=DataProviders.class)
	public void testDeleteUser(String userName) {
		
		Response response=UserEndPoints.deleteUser(userName); 
	      Assert.assertEquals(response.getStatusCode(), 200);
	}
}
