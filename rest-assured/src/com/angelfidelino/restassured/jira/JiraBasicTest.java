package com.angelfidelino.restassured.jira;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.session.SessionFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.given;

public class JiraBasicTest {
    protected static final String JSON_CONTENT_TYPE = "application/json";
    protected static final String MULTIPART_CONTENT_TYPE = "multipart/form-data";
    protected JsonPath projectCreated;
    protected JsonPath issueCreated;
    //protected String sessionId;
    protected SessionFilter sessionFilter = new SessionFilter();
    protected RequestSpecification reqSpecJson;
    protected ResponseSpecification resOKSpecJson;
    @BeforeClass
    public void init(){
        reqSpecJson = new RequestSpecBuilder().setBaseUri("http://localhost:8080")
                .addFilter(sessionFilter)
                .setContentType(ContentType.JSON)
                .build();
        resOKSpecJson = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .build();
       // RestAssured.baseURI = "http://localhost:8080";

        generateCookieBasedSession();

        String newProject = "{\n" +
                "    \"key\": \"MYPROJECT\",\n" +
                "    \"name\": \"MY-PROJECT\",\n" +
                "    \"projectTypeKey\": \"business\",\n" +
                "    \"description\": \"Example Project description\",\n" +
                "    \"lead\": \"AngelFidelino\",\n" +
                "    \"avatarId\": 10200"+
                "}";

        final String response = given().spec(reqSpecJson)
                .body(newProject)
                //.filter(sessionFilter)
                .when().post("/rest/api/2/project")
                .then().log().body()
                .assertThat().statusCode(201).extract().response().asString();
        projectCreated = new JsonPath(response);

        //projectCreated.get("key")
        String issue = "{\n" +
                "    \"fields\": {\n" +
                "        \"project\": {\n" +
                "            \"key\": \""+projectCreated.get("key")+"\"\n" +
                // "            \"key\": \"MYPROJECT\"\n" +
                "        },\n" +
                "        \"summary\": \"something's wrong\",\n" +
                "        \"issuetype\": {\n" +
                "            \"name\": \"Task\"\n" +
                "        }\n" +
                "    }\n" +
                "}";
        final String issueResponse = given().spec(reqSpecJson)
                .body(issue)
                //.filter(sessionFilter)
                .when().log().all().post("/rest/api/2/issue")
                .then().log().body().assertThat().statusCode(201).extract().response().asString();
        issueCreated = new JsonPath(issueResponse);
    }
    @AfterClass
    public void after(){
        String projectKey = projectCreated.get("key");
        given().
                spec(reqSpecJson)
                //.filter(sessionFilter)
                .pathParam("projectKey",projectKey)
                .when().log().all().delete("/rest/api/2/project/{projectKey}")
                .then().log().body()
                .assertThat().statusCode(204).extract().response().asString();
    }

    private void generateCookieBasedSession(){
        given().spec(reqSpecJson).relaxedHTTPSValidation()
                .body("{\"username\": \"AngelFidelino\", \"password\": \"jira5\" }")
                //.filter(sessionFilter)
                .when().post("/rest/auth/1/session")
                .then()
                .spec(resOKSpecJson);
    }

    private void generateTokenByOAuth2(){

    }
}
