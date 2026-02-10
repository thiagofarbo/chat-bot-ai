package com.chatbot.service;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.File;
import java.nio.file.Files;

@Component
public class FileService {

    String getFileContent(){

        Resource resource = new ClassPathResource("documents/user-info.txt");

        try{
            File file = resource.getFile();
            String content = new String(Files.readAllBytes(file.toPath()));
            return content;
        }catch (Exception ex){
            ex.printStackTrace();
        }
        return "";
    }
}
