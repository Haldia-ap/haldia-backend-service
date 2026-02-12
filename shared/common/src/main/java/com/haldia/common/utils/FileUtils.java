package com.haldia.common.utils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;


public class FileUtils {


    public static String  readFileToString(InputStream inputStream){
       String content=null;

       try {
           InputStreamReader isReader = new InputStreamReader(inputStream);
           File file = File.createTempFile("test", ".json");
            FileOutputStream out = new FileOutputStream(file);
            IOUtils.copy(inputStream, out);

            content=new String(Files.readAllBytes(file.toPath()));
           file.deleteOnExit();
       } catch (IOException e) {
            e.printStackTrace();
        }

        return content;
    }

}
