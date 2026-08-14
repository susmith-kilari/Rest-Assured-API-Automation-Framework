package base;

import io.restassured.RestAssured;
import utils.ConfigReader;

import java.util.Properties;

public class BaseTest {
    public static void setup(){
        Properties properties= ConfigReader.loadProperties();
        RestAssured.baseURI=properties.getProperty("baseUrl");
    }
}
