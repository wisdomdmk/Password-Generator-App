/*
* PasswordGenerator.java
* @author Charles KeneChi x23410345
* 3rd May 2025
*/

public class PasswordGenerator { // class definition
    // Declare instance variables (data members)
    private String inputName;
    private int n;
    private char specialChar;
    private String generatedPassword;

    // Constructor
    public PasswordGenerator(String inputName, int n, char specialChar) {
		this.inputName = inputName;
	    this.n = n;
        this.specialChar = specialChar;
    }

    // Setters
    public void setinputName(String inputName) {
        this.inputName = inputName;
    }

    public void setN(int n) {
        this.n = n;
    }

    public void setSpecialChar(char specialChar) {
        this.specialChar = specialChar;
    }

    // Getters
    public String getGeneratedPassword() {
        return generatedPassword;
    }

    // Compute password methods
    public void computePassword() {
        String withoutNth = removeNthCharacter(inputName, n);

        String withSpecial = replaceSpaceWithSpecialChar(withoutNth, specialChar);

        String withRVowels = insertRBeforeVowels(withSpecial);

        String finalPassword = uppercaseSurnameConsonants(withRVowels);
        int passwordLength = finalPassword.length();

        generatedPassword = finalPassword + passwordLength;
    }

    // Compute Step 1: remove every nth non-space character using loop and if statement
    private String removeNthCharacter(String text, int n) {
        StringBuffer result = new StringBuffer();
        int letterCount = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch != ' ') {
                letterCount++;
                if (letterCount % n == 0) {
                    continue; // skip nth characters
                }
            }
            result.append(ch);
        }
        return result.toString();
    }

    // Compute Step 2: Replace space with special character using loop and if statements
    private String replaceSpaceWithSpecialChar(String text, char specialChar) {
        StringBuffer strBuff = new StringBuffer();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == ' ') {
                strBuff.append(specialChar);
            } else {
                strBuff.append(ch);
            }
        }
        return strBuff.toString();
    }

    // Compute Step 3: Insert 'R' before every vowel using loop and if statements
    private String insertRBeforeVowels(String text) {
        StringBuffer strBuff = new StringBuffer();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                strBuff.append('R');
            }
            strBuff.append(ch);
        }
        return strBuff.toString();
    }

    // Compute Step 4: Capitalize consonants in surname using loop and if statements
    private String uppercaseSurnameConsonants(String text) {
        StringBuffer forename = new StringBuffer();
        StringBuffer surname = new StringBuffer();
        boolean separatorFoundFlag = false;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (separatorFoundFlag == false) {
                forename.append(ch);
                if (ch == specialChar) {
                    separatorFoundFlag = true;
                }
            } else {
                surname.append(ch);
            }
        }

        StringBuffer resultSurname = new StringBuffer();
        for (int i = 0; i < surname.length(); i++) {
            char ch = surname.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                resultSurname.append(ch);
            } else {
                resultSurname.append(Character.toUpperCase(ch));
            }
        }

        return forename.toString() + resultSurname.toString();
    }

   // Static method: Returns array of expired or non-valid passwords
   public static String[] getExpiredPasswords(String[] passwords, boolean[] passwordReset) {

       // Step 1: Count the number of passwords which need to be reset
       int count = 0;

       for (int i = 0; i < passwords.length; i++) {
           boolean needsReset = false;

           // Rule 1: Check if password has expired (flag in 90 days)
           if (passwordReset[i] == true) {
               needsReset = true;
           }

           // Rule 2: Check if password contains at least one special character
           boolean hasSpecialChar = false;
           String specials = "!@#$%^&*()_-+=<>?/{}[]|\\~`';:.,";

           for (int j = 0; j < passwords[i].length(); j++) {
               char ch = passwords[i].charAt(j);
               // Check if ch is NOT a letter or a digit (i.e., it's a special character)
               boolean isLetter = (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z');
               boolean isDigit = (ch >= '0' && ch <= '9');

               if (!isLetter && !isDigit) {
                   hasSpecialChar = true;
                   break;
               }
           }

           if (hasSpecialChar == false) {
               needsReset = true;
           }

           // Rule 3: Check minimum length (must be 8 or more characters)
           if (passwords[i].length() < 8) {
               needsReset = true;
           }

           // Count password if any rule fails
           if (needsReset) {
               count++;
           }
       }

       // step 2: Initialize an array to hold the expired/invalid passwords
       String[] expiredPasswords = new String[count];
       int index = 0;

       // Step 3: Iterate again to fill the expiredPasswords array
       for (int i = 0; i < passwords.length; i++) {
           boolean needsReset = false;

           if (passwordReset[i] == true) {
               needsReset = true;
           }

           boolean hasSpecialChar = false;
           for (int j = 0; j < passwords[i].length(); j++) {
               char ch = passwords[i].charAt(j);

               boolean isLetter = (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z');
               boolean isDigit = (ch >= '0' && ch <= '9');

               if (!isLetter && !isDigit) {
                   hasSpecialChar = true;
                   break;
               }
           }

           if (hasSpecialChar == false || passwords[i].length() < 8) {
               needsReset = true;
           }

           // Add password to result array if any rule failed
           if (needsReset) {
               expiredPasswords[index] = passwords[i];
               index++;
           }
       }

       // Step 4: Return the passwords that must be reset
       return expiredPasswords;

   } // Close method for getExpiredPasswords

 // Display users who need to change their passwords
 public static void checkExpiredPasswords(String[] usernames, boolean[] passwordReset, String[] passwords) {
        System.out.println("Users who need to reset their passwords:");

        for (int i = 0; i < passwords.length; i++) {
            boolean needsReset = false;

            // Rule 1: Password is marked as expired
            if (passwordReset[i]) {
                needsReset = true;
            }

            // Rule 2: Special character validation
            boolean hasSpecial = false;
            for (int j = 0; j < passwords[i].length(); j++) {
                char ch = passwords[i].charAt(j);
                if ((ch >= 33 && ch <= 47) || (ch >= 58 && ch <= 64) ||
                    (ch >= 91 && ch <= 96) || (ch >= 123 && ch <= 126)) {
                    hasSpecial = true;
                    break;
                }
            }
            if (!hasSpecial) {
                needsReset = true;
            }

            // Rule 3: Check length
            if (passwords[i].length() < 8) {
                needsReset = true;
            }

            if (needsReset) {
                System.out.println(usernames[i]);
            }
        }
    } // Close method for checkExpiredPasswords

} // Close class - PasswordGenerator
