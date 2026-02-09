package com.gaurav.challenge1wctool;

import com.gaurav.challenge1wctool.functions.NumberOfBytes;
import com.gaurav.challenge1wctool.functions.NumberOfCharacters;
import com.gaurav.challenge1wctool.functions.NumberOfLines;
import com.gaurav.challenge1wctool.functions.NumberOfWords;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.File;

@SpringBootApplication
public class Challenge1WcToolApplication {

    public static void main(String[] args) {
        SpringApplication.run(Challenge1WcToolApplication.class, args);
//        File file = new File("/media/gaurav0850/A02C440B2C43DAC4/Repositories/CodingChallenges/Challenge 1 WC tool/src/main/resources/test.txt");
//        System.out.println(Arrays.toString(args));

        File file = new File(args[args.length - 1]);
        try {
            if (!file.exists()) {
                System.out.println("File does not exists: " + file.toPath());
            } else {
                System.out.println("File selected: " + file.toPath());
                if (args.length == 1) {
                    System.out.println("No arguments provided. Using default options.");
                    perform(file); //default option, perform all operations
                } else {
                    perform(file, args);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void perform(File file, String[] args) {
        for (int i = 0; i < args.length - 1; i++) {
            switch (args[i]) {
                case "-c":
                    System.out.println("Number of bytes: " + NumberOfBytes.perform(file));
                    break;
                case "-l":
                    System.out.println("Number of lines: " + NumberOfLines.perform(file));
                    break;
                case "-w":
                    System.out.println("Number of words: " + NumberOfWords.perform(file));
                    break;
                case "-m":
                    System.out.println("Number of characters: " + NumberOfCharacters.perform(file));
                    break;
                default:
                    System.out.println("Invalid argument :" + args[i]);
                    break;
            }
        }
    }

    private static void perform(File file) {
        System.out.println("Number of bytes: " + NumberOfBytes.perform(file));
        System.out.println("Number of lines: " + NumberOfLines.perform(file));
        System.out.println("Number of words: " + NumberOfWords.perform(file));
        System.out.println("Number of characters: " + NumberOfCharacters.perform(file));
    }
}

