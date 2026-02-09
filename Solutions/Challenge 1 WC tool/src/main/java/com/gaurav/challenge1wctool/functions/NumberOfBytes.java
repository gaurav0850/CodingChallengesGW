package com.gaurav.challenge1wctool.functions;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;

public class NumberOfBytes {

    public static long perform(File file) {
        try {
            return file.length();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}


