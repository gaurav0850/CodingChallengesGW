package com.gaurav.challenge1wctool.functions;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;

public class NumberOfCharacters {

    public static long perform(File file) {
        long numberOfChars = 0;

        try {
            InputStream inputStream = Files.newInputStream(file.toPath());
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (bufferedReader.read() != -1) {
                numberOfChars++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return numberOfChars;
    }
}


