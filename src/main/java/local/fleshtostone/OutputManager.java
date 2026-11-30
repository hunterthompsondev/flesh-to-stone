package local.fleshtostone;

import java.util.List;
import java.util.Scanner;

public class OutputManager {
    public enum ClearMode {
        CLEAR, DIVIDER
    };

    private static final long LETTER_DELAY_MS = 20;
    private static final long CHOICE_DELAY_MS = 500;
    private static final long POST_TEXT_DELAY_MS = 750;
    Scanner scanner;
    ClearMode clearMode;

    public OutputManager(ClearMode clearMode) {
        scanner = new Scanner(System.in);
        this.clearMode = clearMode;
    }

    private void animatedPrintout(final String string, long delayMs) {
        try {
            for (char letter : string.toCharArray()) {
                System.out.print(letter);
                System.out.flush();
                Thread.sleep(delayMs);
            }
        } catch (InterruptedException e) {
        }
        System.out.print("\n");
    }

    public void clear() {
        switch (clearMode) {
            case CLEAR:
                System.out.print("\033[H\033[2J\033[3J");
                System.out.flush();
                break;
            case DIVIDER:
                System.out.println("\n----------------------------------------\n");
                break;
        }
    }

    public int getDecision(final String text, final List<String> choices) {
        // System.out.println(text);
        animatedPrintout(text, LETTER_DELAY_MS);

        System.out.print("\n");
        try {
            Thread.sleep(POST_TEXT_DELAY_MS);
            for (int i = 0; i < choices.size(); i++) {
                System.out.println(i + 1 + ": " + choices.get(i));
                Thread.sleep(CHOICE_DELAY_MS);
            }
        } catch (InterruptedException e) {

        }
        System.out.print("\n");

        String inputStr;
        int input = 1;

        boolean valid = false;
        while (!valid) {
            System.out.print("Decision choice: ");
            inputStr = scanner.nextLine();
            try {
                input = Integer.parseInt(inputStr);
                valid = input >= 1 && input <= choices.size();

            } catch (Exception e) {
            }
        }

        return input - 1;
    }
}
