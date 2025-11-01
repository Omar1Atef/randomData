package Utilities;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.*;
import java.util.Properties;

public class DataUtility
{

    private static final String Test_Data_Path_Json = "src/test/resources/TestData/"; //Test Data Folder Path

    public static String getJsonData(String filename, String field) throws FileNotFoundException
    {
        FileReader fileReader = new FileReader(Test_Data_Path_Json + filename + ".json"); //src/test/resources/TestData/validLoginData.json
        JsonElement jsonElement = JsonParser.parseReader(fileReader);
        return jsonElement.getAsJsonObject().get(field).getAsString();
    }

    private static final String Test_Data_Path_Property = "src/test/resources/TestData/";

    public static String getPropertyData(String filename, String key) throws IOException
    {
        FileInputStream fileInputStream = new FileInputStream(Test_Data_Path_Property + filename + ".properties"); //src/test/resources/TestData/validLoginData.json
        Properties properties = new Properties();
        properties.load(fileInputStream);
        return properties.getProperty(key);
    }




}
