package employee;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojopackage.EmployeeWithoutGmail;

import static io.restassured.RestAssured.*;

public class AddEmployeeWithoutEmail {
	
	@Test
	public void add() {
		
		baseURI = "http://49.249.28.218:8091";
		
		EmployeeWithoutGmail empPojo = new EmployeeWithoutGmail("Test Engineer", "11/01/2000","Tester 1",0,"9876543210","API endpoint testing","Tester","Tester 001\"");
		
		given()
			.contentType(ContentType.JSON)
			.body(empPojo)
		
		.when()
			.post("/employees")
		
		.then()
			.statusCode(500)
			.log().all();
		
	}
	
	
}
