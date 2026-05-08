package com.angelfidelino.restassured.jira;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.session.SessionFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class Authentication {

    protected static final String JSON_CONTENT_TYPE = "application/json";
    protected static final String MULTIPART_CONTENT_TYPE = "multipart/form-data";
    protected SessionFilter sessionFilter = new SessionFilter();
    @Test
    private void generateCookieBasedSession(){

        RequestSpecification reqSpec = new RequestSpecBuilder().setBaseUri("http://localhost:8080")
                .addFilter(sessionFilter)
                .setContentType(ContentType.JSON)
                .build();
        //RestAssured.baseURI = "http://localhost:8080";
        SessionDto sessionDto = given()
                .spec(reqSpec)
                //.contentType(JSON_CONTENT_TYPE)
                .body("{\"username\": \"AngelFidelino\", \"password\": \"jira5\" }")
                .filter(sessionFilter)
                .when().post("/rest/auth/1/session")
                .as(SessionDto.class);
                //.then().log().all()
                //.assertThat().statusCode(200);
        System.out.println("sessionDto: "+sessionDto.getSession().getValue());
        //System.out.println("sessionId: "+sessionFilter.getSessionId());
    }
}
@JsonIgnoreProperties(ignoreUnknown = true)
class SessionDto{
    private Session session;
    public SessionDto() {
    }
    public SessionDto(Session session) {
        this.session = session;
    }
    public Session getSession() {
        return session;
    }
    public void setSession(Session session) {
        this.session = session;
    }
    class Session{
        private String name;
        private String value;
        public Session() {
        }
        public Session(String name, String value) {
            this.name = name;
            this.value = value;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }
}
