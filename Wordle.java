import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

// Autor: Yassir (GitHub: yxssir92)
public class Wordle {

    public static void main(String[] args) {
        // Jede Sprache hat ein eigenes Array mit 50 Wörtern aus fünf Buchstaben.
        String[] germanWords = {
                "APFEL", "BLUME", "LAMPE", "TISCH", "WOLKE",
                "KATZE", "HUNDE", "SONNE", "REGEN", "RADIO",
                "ADLER", "AMPEL", "ANGEL", "ANKER", "AUTOS",
                "BIRNE", "BLATT", "BOGEN", "BOHNE", "BROTE",
                "BRUST", "DAMPF", "DRAHT", "DURST", "EBENE",
                "EIMER", "EISEN", "ENGEL", "ERNTE", "FAHNE",
                "FARBE", "FEDER", "FEIER", "FEUER", "FISCH",
                "FLUSS", "FRAGE", "FUCHS", "GABEL", "GEIST",
                "GLANZ", "GLIED", "GRUND", "HALLE", "HANDY",
                "HAFEN", "HASEN", "HONIG", "INSEL", "JACKE"
        };
        String[] englishWords = {
                "APPLE", "BEACH", "BREAD", "BRICK", "BRUSH",
                "CHAIR", "CHEST", "CLOUD", "DANCE", "DREAM",
                "DRINK", "EARTH", "FIELD", "FLAME", "FLOOR",
                "FLOUR", "FRUIT", "GLASS", "GRAPE", "GRASS",
                "GREEN", "HOUSE", "JUICE", "KNIFE", "LAUGH",
                "LIGHT", "LEMON", "MANGO", "METAL", "MOUSE",
                "MUSIC", "NIGHT", "OCEAN", "PAPER", "PARTY",
                "PEACH", "PHONE", "PILOT", "PLANT", "PLATE",
                "QUEEN", "RIVER", "ROBOT", "SHEEP", "SHIRT",
                "SMILE", "SNAKE", "SPACE", "SPOON", "STONE"
        };

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int language = chooseLanguage(scanner);
        if (language == 0) {
            scanner.close();
            return;
        }

        // boolean speichert entweder true oder false.
        boolean english = language == 1;
        String[] words;
        String yesAnswer;

        // Wortliste und Spieltexte passen zur gewählten Sprache.
        if (english) {
            words = englishWords;
            yesAnswer = "y";
            System.out.println("Welcome to Wordle!");
            System.out.println("Guess a 5-letter English word in 6 attempts.");
            System.out.println("UPPERCASE = correct position, lowercase = wrong position.");
            System.out.println("- = no remaining match for this letter.");
        } else {
            words = germanWords;
            yesAnswer = "j";
            System.out.println("Willkommen bei Wordle!");
            System.out.println("Errate ein deutsches Wort mit 5 Buchstaben in 6 Versuchen.");
            System.out.println("GROSS = richtige Stelle, klein = andere Stelle.");
            System.out.println("- = kein freier Treffer für diesen Buchstaben.");
        }

        String playAgain = yesAnswer;

        // Die gewählte Sprache bleibt für alle weiteren Runden erhalten.
        while (playAgain.equals(yesAnswer)) {
            int wordIndex = random.nextInt(words.length);
            String secretWord = words[wordIndex];

            playRound(scanner, secretWord, english);

            if (english) {
                System.out.println("Play again? (y/n)");
            } else {
                System.out.println("Noch einmal spielen? (j/n)");
            }
            // So beendet sich das Programm auch, wenn die Eingabe geschlossen wird.
            if (!scanner.hasNextLine()) {
                break;
            }
            playAgain = scanner.nextLine().trim().toLowerCase(Locale.ROOT);
        }

        if (english) {
            System.out.println("Thanks for playing!");
        } else {
            System.out.println("Danke fürs Spielen!");
        }
        scanner.close();
    }

    // Liefert 1 für Englisch, 2 für Deutsch oder 0 bei geschlossener Eingabe.
    public static int chooseLanguage(Scanner scanner) {
        while (true) {
            System.out.println("Choose your language. Press 1 for English and 2 for German.");
            System.out.println("Sprache wählen: 1 = Englisch, 2 = Deutsch.");

            if (!scanner.hasNextLine()) {
                return 0;
            }

            String choice = scanner.nextLine().trim();
            if (choice.equals("1")) {
                return 1;
            }
            if (choice.equals("2")) {
                return 2;
            }
            System.out.println("Please enter 1 or 2. / Bitte 1 oder 2 eingeben.");
        }
    }

    // Diese Methode führt genau eine Runde durch.
    public static void playRound(Scanner scanner, String secretWord, boolean english) {
        int attempt = 1;

        while (attempt <= 6) {
            System.out.println();
            if (english) {
                System.out.print("Attempt " + attempt + "/6 - Your word: ");
            } else {
                System.out.print("Versuch " + attempt + "/6 - Dein Wort: ");
            }

            if (!scanner.hasNextLine()) {
                return;
            }

            // Leerzeichen außen entfernen und Kleinbuchstaben vereinheitlichen.
            String guess = scanner.nextLine().trim().toUpperCase(Locale.ROOT);

            if (!isValidGuess(guess)) {
                if (english) {
                    System.out.println("Please enter exactly 5 letters from A to Z.");
                } else {
                    System.out.println("Bitte genau 5 Buchstaben von A bis Z eingeben.");
                }
                // continue springt zurück zum Anfang der Schleife.
                // Eine ungültige Eingabe verbraucht keinen Versuch.
                continue;
            }

            showFeedback(guess, secretWord);

            if (guess.equals(secretWord)) {
                if (english) {
                    System.out.println("You won in " + attempt + " attempt(s)!");
                } else {
                    System.out.println("Gewonnen! Du hast " + attempt + " Versuch(e) gebraucht.");
                }
                return;
            }

            attempt++;
        }

        if (english) {
            System.out.println("You lost. The word was: " + secretWord);
        } else {
            System.out.println("Leider verloren. Das Wort war: " + secretWord);
        }
    }

    // Es werden fünf Buchstaben geprüft, aber kein Wörterbuch für Ratewörter.
    public static boolean isValidGuess(String guess) {
        if (guess.length() != 5) {
            return false;
        }

        for (int i = 0; i < guess.length(); i++) {
            char letter = guess.charAt(i);
            if (letter < 'A' || letter > 'Z') {
                return false;
            }
        }

        return true;
    }

    public static void showFeedback(String guess, String secretWord) {
        // Ohne Treffer bleibt an der jeweiligen Stelle ein Bindestrich stehen.
        char[] hints = {'-', '-', '-', '-', '-'};

        // Merkt, welche Buchstaben des gesuchten Wortes schon verwendet wurden.
        boolean[] used = new boolean[5];

        // Zuerst richtige Positionen markieren. Diese haben Vorrang.
        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == secretWord.charAt(i)) {
                hints[i] = guess.charAt(i); // Großbuchstabe = richtige Stelle.
                used[i] = true;
            }
        }

        // Danach nach gleichen Buchstaben an anderen Positionen suchen.
        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) != secretWord.charAt(i)) {
                for (int j = 0; j < 5; j++) {
                    if (!used[j] && guess.charAt(i) == secretWord.charAt(j)) {
                        hints[i] = Character.toLowerCase(guess.charAt(i));
                        used[j] = true;
                        // Ein Buchstabe darf nur einmal zugeordnet werden.
                        break;
                    }
                }
            }
        }

        for (int i = 0; i < 5; i++) {
            System.out.print(hints[i] + " ");
        }
        System.out.println();
    }
}
