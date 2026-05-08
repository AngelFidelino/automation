package com.angelfidelino.restassured.jira;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;
/**
 * JIRA Server platform REST API reference
 * https://docs.atlassian.com/software/jira/docs/api/REST/7.6.1/
 * */
public class JiraTest extends JiraBasicTest{

    @Test
    public void testAddComment(){
        String comment = "{\n" +
                "    \"body\": \"Comment from unit test\",\n" +
                "    \"visibility\": {\n" +
                "        \"type\": \"role\",\n" +
                "        \"value\": \"Administrators\"\n" +
                "    }\n" +
                "}";
        given().relaxedHTTPSValidation().contentType(JSON_CONTENT_TYPE)
                .pathParam("issueKey", issueCreated.get("key"))
                .body(comment)
                .filter(sessionFilter)
                .when().post("/rest/api/2/issue/{issueKey}/comment")
                .then().assertThat().statusCode(201);

    }

    @Test
    public void testAddAttachment(){
        //String pathName = "C:\\Users\\angelfidelino.lopez\\Globant-ProjectsCode\\IdeaProjects\\CodingExercises\\rest-assured\\src\\com\\angelfidelino\\restassured\\Test.txt";

        given().contentType(MULTIPART_CONTENT_TYPE)
                .header("X-Atlassian-Token", "no-check")
                .filter(sessionFilter)
                .pathParam("issueKey", issueCreated.get("key"))
                .multiPart("file", new File("src/com/angelfidelino/restassured/Test.txt"))
                .when().post("rest/api/2/issue/{issueKey}/attachments")
                .then().log().all().assertThat()
                .statusCode(200);
    }

}
