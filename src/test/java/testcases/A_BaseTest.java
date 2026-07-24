package testcases;
import static io.restassured.RestAssured.given;

import org.testng.annotations.BeforeTest;

import io.restassured.RestAssured;
import io.restassured.filter.session.SessionFilter;
import utility.ConfigReader;

public class A_BaseTest {

	//protected static String sessionCookie;
	protected static SessionFilter session;
	protected static int cartId;

	 @BeforeTest
	    public void setup() {

	    	System.out.println("Executed Once**************");
	     session=new SessionFilter();
	        RestAssured.baseURI = ConfigReader.get("base.url");
	        login();
	        //System.out.println(ConfigReader.get("base.url"));
	    }

	    static void login()
	    {
	    	given()
			.header("Content-Type","application/json")
			.body("{\"email\":\"" + ConfigReader.get("username") +
	                "\",\"password\":\"" + ConfigReader.get("password") + "\"}")
			.filter(session)
			.when().post(ConfigReader.get("login.endpoint"));
	    }




}
