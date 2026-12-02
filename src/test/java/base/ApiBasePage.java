package base;

import io.restassured.RestAssured;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class ApiBasePage {

    protected static final String BASE_URI = "https://dev.emeli.in.ua/wp-json/wp/v2";
    protected static final String USERNAME = System.getenv("WP_USERNAME");
    protected static final String PASSWORD = System.getenv("WP_PASSWORD");

    @BeforeClass
    public static void setup() {
        System.out.println("=== Setting up API test configuration ===");
        RestAssured.baseURI = BASE_URI;
        RestAssured.authentication = RestAssured.preemptive().basic(USERNAME, PASSWORD);
    }

    @AfterClass
    public static void teardown() {
        System.out.println("=== API Test Execution Finished ===");
    }
}
