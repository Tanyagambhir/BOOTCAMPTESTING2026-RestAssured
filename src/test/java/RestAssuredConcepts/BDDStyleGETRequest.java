//Write RestAssured Program using BDD Style to verify Status Code
package RestAssuredConcepts;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class BDDStyleGETRequest {
	
	@Test
	public void GetBookingIds_VerifyStatusCode() {
		
		//Given
		RestAssured.given()
		.baseUri("https://restful-booker.herokuapp.com")
		.when().get("/booking")
		.then()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK");
	}
}
