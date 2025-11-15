import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String secretWord = "spanish";
        int maximumAttempts = 5;
        int attempts = 0;
        boolean guessedWord = false;
        char[] guessedLetters = new char[secretWord.length()];

        for (int i = 0; i < guessedLetters.length; i++) {
            guessedLetters[i] = '_';
        }

        while (attempts < maximumAttempts && guessedWord == false) {
            System.out.println(
                    "The word to guess so far is: " + String.valueOf(guessedLetters) + " and has "
                            + secretWord.length() + " letters");
            System.out.println("Enter any 1 letter");
            char letter = Character.toLowerCase(scanner.next().charAt(0));
            boolean correctLetter = false;

            for (int i = 0; i < secretWord.length(); i++) {
                if (secretWord.charAt(i) == letter) {
                    guessedLetters[i] = letter;
                    correctLetter = true;
                }
            }

            if (correctLetter == false) {
                attempts++;
                System.out.println("you have " + (maximumAttempts - attempts) + " attempts");
            }

            if (String.valueOf(guessedLetters).equals(secretWord)) {
                guessedWord = true;
                System.out.println("Congratulations 🎉, you have discovered the hidden word");
            }
        }

        if (guessedWord == false) {
            System.out.println("You have lost 😵, your attempts are over.");
        }

        scanner.close();

    }

}
