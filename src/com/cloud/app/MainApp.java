package com.cloud.app;

import com.cloud.service.UploadService;

public class MainApp {

    public static void main(String[] args) {

        String filePath = "D:/VS code/CloudFireStorage/src/App.java";   // change this
        String fileName = "abc.txt";

        UploadService.uploadFile(filePath, fileName);
    }
}