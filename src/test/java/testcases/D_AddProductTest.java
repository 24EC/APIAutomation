package testcases;

import static io.restassured.RestAssured.given;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import payloads.AddProductToCartPayload;
import utility.ConfigReader;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;

public class D_AddProductTest extends A_BaseTest {

	  private static final Logger logger =
			  LogManager.getLogger(D_AddProductTest.class);

			  @Test void addValidProductToCart() {
			  logger.debug("add Valid Product Test Case Started");
			  Response response = given()
			  .header("Content-Type","application/json")
			  .filter( session)
			  .body(AddProductToCartPayload.postCorrectItem())
			  .when() .post(ConfigReader.get("postProduct.endpoint"))
			  .then() .statusCode(201)
			  .extract()
			  .response();
			  
			  cartId = response.jsonPath().getInt("cartId");
			  System.out.println(cartId+"***");

			  //IS THE PRODUCT WHICH IS ADDED SHOWING IN CART

				
				  given().filter(session)
				 
				  .when().get(ConfigReader.get("getCartDetail.endpoint"))
				  .then().statusCode(200)
				  .body("cartId", hasItem(cartId));
				
				  logger.debug("add Valid Product Test Case Terminated Successfully");
				 


			  }

			  @Test void addInvalidProductToCart() {
			  logger.debug("add Invalid Product Test Case Started");

			  given() .header("Content-Type","application/json")
			  .filter(session)
			  .body(AddProductToCartPayload.postIncorrectItem())

			  .when() .post(ConfigReader.get("postProduct.endpoint"))

			  .then() .statusCode(404);
			  logger.debug("add Invalid Product Test Case Terminated Successfully");


			  }

}
