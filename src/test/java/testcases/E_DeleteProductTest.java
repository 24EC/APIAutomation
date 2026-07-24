package testcases;

import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import utility.ConfigReader;

public class E_DeleteProductTest extends A_BaseTest {

	 @Test void validateDeleteProduct() {
		
		  logger.debug("validate delete Product Test Case Started");

		  // RestAssured.baseURI = ConfigReader.get("base.url"); //
		  System.out.println("DELETE"+session);
		  //System.out.println("DELETE2"+ConfigReader.get("productId"));
		  //System.out.println("DELETE3"+ConfigReader.get("deleteProductId.endpoint"));
				 given()
				 .filter(session)
				 .pathParam("cartId", cartId)
				 .when().delete(ConfigReader.get("deleteProductId.endpoint"))
				 .then().statusCode(200);
				 //logger.debug("validate delete Product Test Case Terminated successfully");
		  }
		  @Test
		  void validateReDeleteProduct() {
		//  logger.debug("validate Re delete Product Test Case Started");
		 given()
		.filter(session)
		.pathParam("cartId",cartId)
		 .when().delete(ConfigReader.get("deleteProductId.endpoint"))
		 .then().statusCode(404); //.header(Cookie, null) logger.
		 logger.debug("validate Re delete Product Test Case terminated successfully");

		  }

}
