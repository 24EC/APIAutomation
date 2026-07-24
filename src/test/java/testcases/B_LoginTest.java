package testcases;

import static io.restassured.RestAssured.given;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.filter.session.SessionFilter;
import io.restassured.response.Response;
import utility.ConfigReader;

public class B_LoginTest extends A_BaseTest {

	private static final Logger Logger= LogManager.getLogger(B_LoginTest.class);

	@Test
	void validateLoginSuccess() {
		Logger.debug("validate login Test Case Started");
		// RestAssured.baseURI = ConfigReader.get("base.url");
		 SessionFilter session= new SessionFilter();

		Response response = given()
				.header("Content-Type", "application/json")
				.body("{\"email\":\""+ConfigReader.get("username")+
						"\",\"password\":\""+ConfigReader.get("password")+"\"}")
				.filter(session)
				.when().post(ConfigReader.get("login.endpoint"));

				response.then().statusCode(200);

				//this.sessionCookie = response.getCookie(ConfigReader.get("cookie.name"));
				System.out.println(session+"*********");
				Assert.assertNotNull(session, "Cookie missing");

				//.header(Cookie, null)
				Logger.debug("validate login Test case termitnated successfullty");
	}

	@Test
	void validateIncorrectCredential() {

		Logger.debug("validate  incorrect login Test Case Started successfully");
		// RestAssured.baseURI = ConfigReader.get("base.url");

		Response response = given()
				.header("Content-Type", "application/json")
				.body("{\"email\":\""+ConfigReader.get("username")+
						"\",\"password\":\""+ConfigReader.get("incorrectPassword")+"\"}")
				.filter(session)
				.when().post(ConfigReader.get("login.endpoint"));

				response.then().statusCode(401);

				Logger.debug("validate incorrect login Test case termitnated successfullty");
	}


}
