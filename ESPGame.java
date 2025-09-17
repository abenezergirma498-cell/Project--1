/*
 * Class: CMSC203 
 * Instructor:
 * Description: (Give a brief description for each Class)
 * Due: MM/DD/YYYY
 * Platform/compiler:
 * I pledge that I have completed the programming assignment 
* independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: __________
*/
import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;

public class ESPGame {
    public static void main(String[] args) {
        // Constants
        final String OPTION_1 = "1";
        final String OPTION_2 = "2";
        final String OPTION_3 = "3";
        final String OPTION_4 = "4";
        final String YES = "Yes";
        final String FILENAME = "colors.txt";
        
        Scanner scanner = new Scanner(System.in);
        java.util.Random random = new java.util.Random();
        boolean continueGame = true;
        int totalCorrect = 0;
        
        System.out.println("CMSC203 Assignment1: Test your ESP skills!");
        System.out.println("Welcome to ESP - extrasensory perception!");
        
        while (continueGame) {
            System.out.println("Would you please choose one of the 4 options from the menu:");
            System.out.println("1- read and display on the screen first 16 names of colors from a file colors.txt, so the player can select one of them names of colors.");
            System.out.println("2- read and display on the screen first 10 names of colors from a file colors.txt, so the player can select one of them names of colors.");
            System.out.println("3- read and display on the screen first 5 names of colors from a file colors.txt, so the player can select one of them names of colors.");
            System.out.println("4- Exit from a program");
            System.out.print("Enter the option: ");
            
            String option = scanner.nextLine();
            
            if (option.equals(OPTION_4)) {
                break;
            }
            
            if (!option.equals(OPTION_1) && !option.equals(OPTION_2) && !option.equals(OPTION_3)) {
                System.out.println("Invalid option. Please try again.");
                continue;
            }
            
            System.out.print("Enter the filename: ");
            String filename = scanner.nextLine();
            
            int colorCount = 0;
            if (option.equals(OPTION_1)) colorCount = 16;
            if (option.equals(OPTION_2)) colorCount = 10;
            if (option.equals(OPTION_3)) colorCount = 5;
            
            System.out.println("There are " + colorCount + " colors from a file:");
            
            // Display colors by reading file multiple times
            try {
                File file = new File(FILENAME);
                Scanner fileScanner = new Scanner(file);
                
                // Display colors
                int displayCount = 1;
                while (displayCount <= colorCount && fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    System.out.println(displayCount + " " + line);
                    displayCount++;
                }
                fileScanner.close();
                
                // Game rounds
                int correctGuesses = 0;
                
                // Round 1
                System.out.println("\nRound 1");
                System.out.println("I am thinking of a color.");
                System.out.println("Is it one of list of colors above?");
                System.out.print("Enter your guess: ");
                String guess1 = scanner.nextLine();
                
                int random1 = random.nextInt(16) + 1;
                String color1 = "";
                fileScanner = new Scanner(file);
                int count1 = 1;
                while (count1 <= random1 && fileScanner.hasNextLine()) {
                    color1 = fileScanner.nextLine();
                    count1++;
                }
                fileScanner.close();
                
                if (guess1.equalsIgnoreCase(color1)) {
                    correctGuesses++;
                }
                System.out.println("I was thinking of " + color1 + ".");
                
                // Round 2
                System.out.println("\nRound 2");
                System.out.println("I am thinking of a color.");
                System.out.println("Is it one of list of colors above?");
                System.out.print("Enter your guess: ");
                String guess2 = scanner.nextLine();
                
                int random2 = random.nextInt(16) + 1;
                String color2 = "";
                fileScanner = new Scanner(file);
                int count2 = 1;
                while (count2 <= random2 && fileScanner.hasNextLine()) {
                    color2 = fileScanner.nextLine();
                    count2++;
                }
                fileScanner.close();
                
                if (guess2.equalsIgnoreCase(color2)) {
                    correctGuesses++;
                }
                System.out.println("I was thinking of " + color2 + ".");
                
                // Round 3
                System.out.println("\nRound 3");
                System.out.println("I am thinking of a color.");
                System.out.println("Is it one of list of colors above?");
                System.out.print("Enter your guess: ");
                String guess3 = scanner.nextLine();
                
                int random3 = random.nextInt(16) + 1;
                String color3 = "";
                fileScanner = new Scanner(file);
                int count3 = 1;
                while (count3 <= random3 && fileScanner.hasNextLine()) {
                    color3 = fileScanner.nextLine();
                    count3++;
                }
                fileScanner.close();
                
                if (guess3.equalsIgnoreCase(color3)) {
                    correctGuesses++;
                }
                System.out.println("I was thinking of " + color3 + ".");
                
                totalCorrect += correctGuesses;
                
                System.out.println("\nGame Over");
                System.out.println("You guessed " + correctGuesses + " out of 3 colors correctly.");
                
                // Write to file
                PrintWriter writer = new PrintWriter("EspGameResults.txt");
                writer.println("Game Over");
                writer.println("You guessed " + correctGuesses + " out of 3 colors correctly.");
                writer.close();
                
            } catch (Exception e) {
                System.out.println("Error: File not found or cannot be read.");
                continue;
            }
            
            System.out.print("\nWould you like to continue a Game? Type Yes/No: ");
            String choice = scanner.nextLine();
            if (!choice.equalsIgnoreCase(YES)) {
                continueGame = false;
            }
        }
        
        // User information
        System.out.print("\nEnter your name: ");
        String name = scanner.nextLine();
        System.out.print("Describe yourself: ");
        String description = scanner.nextLine();
        System.out.print("Due Date (MM/DD/YY): ");
        String dueDate = scanner.nextLine();
        
        // Get current date (manual format)
        java.util.Date now = new java.util.Date();
        String currentDate = String.format("%1$tm/%1$td/%1$ty", now);
        
        System.out.println("Username: " + name);
        System.out.println("User Description: " + description);
        System.out.println("Date: " + currentDate);
        
        // Final output to file
        try {
            PrintWriter writer = new PrintWriter("EspGameResults.txt");
            writer.println("Game Over");
            writer.println("You guessed " + totalCorrect + " out of " + (continueGame ? "3" : "multiple") + " colors correctly.");
            writer.println("Due Date: " + dueDate);
            writer.println("Username: " + name);
            writer.println("User Description: " + description);
            writer.println("Date: " + currentDate);
            writer.close();
        } catch (Exception e) {
            System.out.println("Error writing to file.");
        }
        
        scanner.close();
    }
}