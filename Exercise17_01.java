/* 
Name: exercise1_starter.java
Purpose: Starter code for Exercise 1: Write 100 random integers to a text file
Author: Masoud Moawiye
Date: 1/12/2025
*/


import java.io.*;

public class Exercise17_01 {

    public static void main(String[] args) throws IOException {

        // create the file
        File file = new File("Exercise17_01.txt");

        // create PrintWriter in append mode
        PrintWriter output = new PrintWriter(new FileWriter(file, true));

        // write 100 random integers
        for (int i = 0; i < 100; i++) {
            int num = (int)(Math.random() * 100);
            output.print(num + " ");
        }

        // close the file
        output.close();

        System.out.println("100 random integers written to Exercise17_01.txt");
    }
}
