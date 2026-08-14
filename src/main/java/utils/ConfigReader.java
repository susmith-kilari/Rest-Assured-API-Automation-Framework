package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    public static Properties loadProperties() {
        Properties properties = new Properties();
        try{
            FileInputStream file=new FileInputStream("src/main/resources/Config.Properties");
            properties.load(file);

        }catch(IOException e){
            e.printStackTrace();
        }
        return properties;
    }
}