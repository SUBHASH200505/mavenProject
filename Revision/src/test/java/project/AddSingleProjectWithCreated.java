package project;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojopackage.ProjectPojo;

import static io.restassured.RestAssured.*;

public class AddSingleProjectWithCreated {

	
	@Test(priority = 1)
	public void addProject() {
		
		baseURI = "http://49.249.28.218:8091";
		
		ProjectPojo pojo = new ProjectPojo("Tester","Testing API endpoints","Ongoing",0);
		
		given()
			.contentType(ContentType.JSON)
			.body(pojo)
		
		.when()
			.post("/addProject")
		
		.then()
			.statusCode(201)
			.log().all();
		
	}
	
}
