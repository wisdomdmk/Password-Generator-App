/*
* PasswordGeneratorApp.java
* @author Charles KeneChi x23410345
* 3rd May 2025
*/

import java.util.Scanner; // Java utility for user input

public class PasswordGeneratorApp { // Class definition
    public static void main(String[] args) {  // Main method
        // Declare variables
        Scanner input;
        String name;
        int n;
        char specialChar = ' ';
        String response;
        boolean hasUppercase;
		boolean hasTwoWords;

        // Loop to be used for the application
        do {
            // Declare objects and create objects
            input = new Scanner(System.in);
            PasswordGenerator generator;

            // Input
            do {
			    System.out.println("Please enter your forename surname in lowercase letters (e.g. charles kenechi): ");
			    name = input.nextLine();

			    // Step 1: Search for upper case letters
			    hasUppercase = false;
			    for (int i = 0; i < name.length(); i++) {
			        if (Character.isUpperCase(name.charAt(i))) {
			            hasUppercase = true;
			            break;
			        }
			    }

			 	// Step 2: Word count
			    int wordCount = 0;
			    boolean inWord = false;

			    for (int i = 0; i < name.length(); i++) {
			        char ch = name.charAt(i);
			        if (ch != ' ') {
			            if (!inWord) {
			                wordCount++;
			                inWord = true;
			            }
			        } else {
			            inWord = false;
			        }
			    }

			    hasTwoWords = (wordCount == 2);

			    // Print errors
			    if (hasUppercase) {
			        System.out.println("Error: Name must be in lowercase letters. Please try again.");
			    }
			    if (!hasTwoWords) {
			        System.out.println("Error: You must enter exactly two words (forename and surname). Please try again.");
			    }

				} while (hasUppercase || !hasTwoWords);


            // Check/validate 'n' input (3, 4, or 5)
            do {
                System.out.println("Please enter any of these nummbers n (3, 4 or 5):");
                n = input.nextInt();
                input.nextLine(); // newline
            } while (n != 3 && n != 4 && n != 5);

            // Check special character input
			boolean validSpecialChar = false;
			char[] validChars = {'@', '#', '$', '%', '&', '*'};

			do {
			    System.out.println("Please enter any special character (e.g., @, #, $, %, &, *):");
			    String inputChar = input.nextLine();
			    if (inputChar.length() == 1) {
			        specialChar = inputChar.charAt(0);

			        // Check if entered character is a valid special character
			        for (int i = 0; i < validChars.length; i++) {
			            if (specialChar == validChars[i]) {
			                validSpecialChar = true;
			                break;
			            }
			        }
			    }
			} while (!validSpecialChar);

            // Process
            generator = new PasswordGenerator(name, n, specialChar);
            generator.computePassword();

            // Output
            System.out.println("Generated Password: " + generator.getGeneratedPassword());

            // Static method test
            String[] usernames = {"alice123", "bob456", "charlie789", "dave321"};
            boolean[] passwordReset = {false, true, true, false};
            String[] passwords = {"pass@1", "bobpass@12", "c#word!", "dave12"};

            System.out.println("\nChecking for expired passwords...");
            PasswordGenerator.checkExpiredPasswords(usernames, passwordReset, passwords);

            // Ask user to rerun application
            System.out.println("\nWould you like to run the application again? (Enter 'yes' or anything other than yes to exit): ");
            response = input.nextLine();

        } while (response.equalsIgnoreCase("yes"));

        System.out.println("Thank you for using the Password Generator Application! Good bye!");

    } // Main
} // Class
