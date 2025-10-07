package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class StoriesApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] storyTitles = {"goldilocks.txt", "hansel_and_gretel.txt",
                "and mary_had_a_little_lamb.txt"};

        System.out.println("Choose the name of the story (1. goldilocks.txt, 2. hansel_and_gretel.txt\n" +
                "3. and mary_had_a_little_lamb.txt): ");
        int choice = scanner.nextInt();
        switch (choice){
            case 1 -> {
                try {
                    BufferedReader bufReader = new BufferedReader(new FileReader(storyTitles[0]));
                    String line;
                    int i = 0;
                    while((line = bufReader.readLine()) != null) {
                        i++;
                        System.out.println(i +". " + line);
                    }
                    bufReader.close();
                }
                catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            case 2 -> {
                try {
                    BufferedReader bufReader = new BufferedReader(new FileReader(storyTitles[1]));
                    String line;
                    int i = 0;
                    while((line = bufReader.readLine()) != null) {
                        i++;
                        System.out.println(i +". " + line);
                    }
                    bufReader.close();
                }
                catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            case 3 -> {
                try {
                    BufferedReader bufReader = new BufferedReader(new FileReader(storyTitles[2]));
                    String line;
                    int i = 0;
                    while((line = bufReader.readLine()) != null) {
                        i++;
                        System.out.println(i +". " + line);
                    }
                    bufReader.close();
                }
                catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }


        scanner.close();
    }
}
