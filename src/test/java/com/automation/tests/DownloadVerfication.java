package com.automation.tests;

import java.io.File;

public class DownloadVerfication {

    public static void main(String[] args) {

        String downloadPath = "C:\\Users\\YourName\\Downloads";
        String fileName = "sampleFile.jpeg";

        File file = new File(downloadPath + "\\" + fileName);

        if (file.exists()) {
            System.out.println("File downloaded successfully");
        } else {
            System.out.println("File NOT downloaded");
        }
    }
}