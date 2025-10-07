package com.pluralsight;
import java.io.*;
import java.util.Scanner;

public class BedtimeStories {


    public static void main(String[] args) {

        try {
            Scanner scan = new Scanner(System.in);
            System.out.println("Please choose a story from the list:\n" +
                    "===> goldilocks\n" +
                    "===> hansel_and_gretel\n" +
                    "===> mary_had_a_little_lamb");
            System.out.print("Enter the name of a story: ");
            String story = scan.nextLine();

            FileReader fileReader = new FileReader("src/main/resources/"+story+".txt");
            BufferedReader bufReader = new BufferedReader(fileReader);

            String input;

            while((input = bufReader.readLine()) != null) {
                System.out.println(input);
            }

            bufReader.close();
        } catch (IOException e) {
//            e.printStackTrace();
            System.out.println("Please only write the exact name of the story and try again.");
        }
    }
}
