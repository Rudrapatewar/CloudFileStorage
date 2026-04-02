package com.cloud.service;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class UploadService {

    public static void uploadFile(String filePath, String fileName) {
        try {
            String bucketName = EnvLoader.get("FIREBASE_BUCKET");

            String firebaseUrl = "https://firebasestorage.googleapis.com/v0/b/"
                    + bucketName + "/o?name=" + fileName;

            File file = new File(filePath);
            FileInputStream fis = new FileInputStream(file);

            URL url = new URL(firebaseUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/octet-stream");

            OutputStream os = conn.getOutputStream();

            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }

            os.close();
            fis.close();

            int responseCode = conn.getResponseCode();
            System.out.println("Upload Done! Response Code: " + responseCode);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}