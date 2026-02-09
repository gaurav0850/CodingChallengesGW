package com.gaurav.challenge1wctool.functions;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Scanner;

public class NumberOfLines {

    public static long perform(File file) {

        long numberOfLines = 0;
        try {
            InputStream inputStream = Files.newInputStream(file.toPath());
            Scanner sc = new Scanner(inputStream);
            while (sc.hasNextLine()) {
                numberOfLines++;
                sc.nextLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return numberOfLines;
    }
}
