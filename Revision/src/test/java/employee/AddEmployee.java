package employee;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojopackage.EmployeePojo;

import static io.restassured.RestAssured.*;

public class AddEmployee {

	@Test
	public void addEmployee() {
		
		baseURI = "http://49.249.28.218:8091";
		
		EmployeePojo empPojo = new EmployeePojo("Test Engineer", "11/01/2000","tester01@gmail.com","Tester 1",0,"9876543210","API endpoint testing","Tester","Tester 001");
		
		given()
			.contentType(ContentType.JSON)
			.body(empPojo)
			
		.when()
			.post("/employees")
		
		.then()
			.statusCode(201)
			.log().all();
	}
	
}