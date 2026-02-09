package com.gaurav.challenge1wctool;

import com.gaurav.challenge1wctool.functions.NumberOfBytes;
import com.gaurav.challenge1wctool.functions.NumberOfCharacters;
import com.gaurav.challenge1wctool.functions.NumberOfLines;
import com.gaurav.challenge1wctool.functions.NumberOfWords;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;

@SpringBootApplication
public class Challenge1WcToolApplication {

    public static void main(String[] args) {
        SpringApplication.run(Challenge1WcToolApplication.class, args);
        File file = new File("/media/gaurav0850/A02C440B2C43DAC4/Repositories/CodingChallenges/Challenge 1 WC tool/src/main/resources/test.txt");
        try {

            perform(file);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void perform(File file) {
        System.out.println("Number of bytes: " + NumberOfBytes.perform(file));
        System.out.println("Number of lines: " + NumberOfLines.perform(file));
        System.out.println("Number of words: " + NumberOfWords.perform(file));
        System.out.println("Number of characters: " + NumberOfCharacters.perform(file));
    }

}
