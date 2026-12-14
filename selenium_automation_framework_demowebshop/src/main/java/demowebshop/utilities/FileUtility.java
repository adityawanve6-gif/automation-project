package demowebshop.utilities;

import java.io.FileInputStream;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
    public String readKeyValue(String filePath, String key) throws  FileNotFoundException,IOException {
        Properties property=new Properties();
        property.load(new FileInputStream(filePath));
        return property.getProperty(key);
    } 
}
