package testcases;
import static io.restassured.RestAssured.given;

import java.io.*;
import io.restassured.response.Response;
import utility.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;

public class C_ProductDetailsTest extends A_BaseTest {

	  private static final Logger logger = LogManager.getLogger(C_ProductDetailsTest.class);

	  @Test void validategetProductList() {
	  logger.debug("validate get Product List Test Case started successfully");

	  // RestAssured.baseURI = ConfigReader.get("base.url");

	  //System.out.println("******SESSIONID"+this.sessionCookie); Response response
	  given()
	  .filter(session)
	  .when().get(ConfigReader.get("getProduct.endpoint"))

	  .then()
	  .statusCode(200)
	  .body(matchesJsonSchema (new 
			  File("J:\\Eclipse Workspace\\APIProject\\src\\test\\resources\\productSchema.json"
	  )));
	  logger.debug("validate get Product List Test Case terminated successfully");



	  //.header(Cookie, null) }
	  }
}
