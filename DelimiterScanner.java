/*
 * Adi Avraham
 * Project 1: Delimiter Matching
 * January 18th, 2025
 * 
 * The DelimiterScanner class contains all the logic to get the next character while skipping through comments, string/char literals, 
 * and whitespace. The class will report back the next number while tracking the position of the "cursor" and contains basic operations
 * to manipulate the stack, so that the main class can track delimiters.
 */

import java.util.EmptyStackException;
import java.util.Stack;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileNotFoundException;

public class DelimiterScanner {

    private Stack<Character> stack = new Stack<Character>(); // Stack to hold delimiters
    private BufferedReader reader; // Scanner to read the file
    private int lineNumber = 1; // Line Number
    private int charNumber; // Character Number

    // Constructor
    public DelimiterScanner(String filename) {
        
        try {

            reader = new BufferedReader(new FileReader(filename));

        } catch (FileNotFoundException e) {

            System.out.println("File not found");

        }

    }

    // Gets the next character and does some funky stuff too to check for conditions
    public char getNextCharacter() {

        int c = readNextChar();

        // remove blank spaces and new lines 
        while ((char)c == ' ' || (char)c == '\n' || (char)c == '\r') {
            
            if ((char)c == '\n' || (char)c == '\r') {

                lineNumber++;
                charNumber = 0;

            } else if ((char)c == ' ') {

                charNumber++;

            }

            c = readNextChar();

        }
        
        // Check for comment line and skip it
        if ((char)c == '/') {

            c = readNextChar();
            charNumber++;

            if ((char)c == '/') {

                while ((char)c != '\n') {

                    c = readNextChar();

                }

                lineNumber++;
                charNumber = 0;

            // Check for comment block instead of just line
            } else if ((char)c == '*') {
                
                while ((char)c != '*') {

                    c = readNextChar();
                    charNumber++;

                    if ((char)c == '\n') {

                        charNumber = 0;
                        lineNumber++;

                    }

                }

                // Check to see if comment block is really ending or if its a random *
                if ((char)c == '/') {

                    c = readNextChar();
                    charNumber++;

                } else {

                    while ((char)c != '*') {

                        c = readNextChar();
                        charNumber++;

                        if ((char)c == '\n') {

                            charNumber = 0;
                            lineNumber++;
    
                        }
    
                    }

                }

            }

        }

        // Check for char literals and skip them too
        if ((char)c == '\'') {

            c = readNextChar();
            charNumber++;

            while ((char)c != '\'') {

                if ((char)c == '\\') {

                    c = readNextChar();
                    charNumber++;

                }

                c = readNextChar();
                charNumber++;

            }

        }
        
        // Check for String literals and skip them too
        if ((char)c == '\"') {

            c = readNextChar();
            charNumber++;

            while ((char)c != '\"') {

                c = readNextChar();
                charNumber++;

                if ((char)c == '\\') {

                    c = readNextChar();
                    c = readNextChar();
                    charNumber++;
                    charNumber++;

                }
            }
        }

        // check to see if file ended, otherwise return char 
        if (c == -1) {

            return (char)-1;

        } else {

            charNumber++;
            return (char)c;

        }

    }

    public int[] getCurrentPosition() {

        int[] position = {lineNumber, charNumber-1};
        return position;

    }

    public void insertDelimiter(char c) {

        stack.push(c);

    }

    public char peekDelimiter() {

        try {

            return stack.peek();

        } catch (EmptyStackException e) {

            return ' ';

        }
    }

    public void popDelimiter() {

        stack.pop();

    }

    private int readNextChar() {

        try {

            return reader.read();

        } catch (IOException e ) {

            System.out.println("Error reading file");
            return -1;
            
        }
    }
}