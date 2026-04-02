package com.cloud.service;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class EnvLoader {

    private static Map<String, String> envMap = new HashMap<>();

    static {
        try {
            BufferedReader br = new BufferedReader(new FileReader(".env"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    envMap.put(parts[0], parts[1]);
                }
            }

            br.close();
        } catch (Exception e) {
            System.out.println("Error loading .env file");
        }
    }

    public static String get(String key) {
        return envMap.get(key);
    }
}