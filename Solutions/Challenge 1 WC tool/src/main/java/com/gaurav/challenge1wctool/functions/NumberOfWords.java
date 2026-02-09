package com.gaurav.challenge1wctool.functions;

import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.util.Scanner;

public class NumberOfWords {

    public static long perform(File file) {
        long numberOfWords = 0;
        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNext()) {
                numberOfWords++;
                sc.next();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return numberOfWords;
    }
}


