/*
 * Adi Avraham
 * Project 1: Delimiter Matching
 * January 18th, 2025
 * 
 * The main class prompts the user to enter a file name until its matching, then repeatedly calls next characters 
 * while looking for delimiters. Once a delimiter is found, the loop ends and it reports the position of the mismatch. 
 */

import java.io.File;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        
        DelimiterScanner ds;
        Scanner scanner = new Scanner(System.in);
        boolean i = false;
        String filename = "";

        while (i == false) {

            System.out.print("Please enter the name of the file you wish to scan: ");
            filename = scanner.nextLine();
            File f = new File(filename);
            
            if (f.exists() == true) {

                i = true;

            } else {

                i = false;
                System.out.println("Try again");

            }

        }

        scanner.close();

        ds = new DelimiterScanner(filename);

        char nextChar = ' ';
        char[] delimiters = {'(', ')', '{', '}', '[', ']'};
        Set<Character> delimiterSet = new HashSet<>();

        for (char c : delimiters) {

            delimiterSet.add(c);

        }

        while (nextChar != (char)-1) {

            // Get next character
            nextChar = ds.getNextCharacter();

            // Check for end of file
            if (nextChar == (char)-1) {

                System.out.println("End of file");
                break;

            } 

            // Check if character is a delimiter
            if (delimiterSet.contains(nextChar)) {

                if (nextChar == '(' || nextChar == '[' || nextChar == '{') {

                    ds.insertDelimiter(nextChar);

                }

                if (nextChar == ')' || nextChar == ']' || nextChar == '}') {

                    if (ds.peekDelimiter() == '(' && nextChar == ')') {

                        ds.popDelimiter();

                    } else if (ds.peekDelimiter() == '[' && nextChar == ']') {

                        ds.popDelimiter();

                    } else if (ds.peekDelimiter() == '{' && nextChar == '}') {

                        ds.popDelimiter();

                    } else {

                        System.out.println("Mismatched delimiter: " + nextChar + " at line " + ds.getCurrentPosition()[0] + " character " + ds.getCurrentPosition()[1]);
                        break;
                        
                    }

                }
                        
            }

        }

    }
    
}
