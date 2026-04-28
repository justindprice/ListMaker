import java.util.Scanner;

public class SafeInput {

    public static String getString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.trim().isEmpty());
        return retString;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retVal = 0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + " [" + low + "-" + high + "]: ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear the newline
                if (retVal >= low && retVal <= high) {
                    done = true;
                } else {
                    System.out.println("\nNumber is out of range [" + low + "-" + high + "]: " + retVal);
                }
            } else {
                trash = pipe.nextLine();
                System.out.println("You must enter an integer: " + trash);
            }
        } while (!done);

        return retVal;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String input = "";
        boolean done = false;
        boolean retVal = false;

        do {
            System.out.print("\n" + prompt + " [Y/N]: ");
            input = pipe.nextLine().trim().toUpperCase();
            if (input.equals("Y")) {
                retVal = true;
                done = true;
            } else if (input.equals("N")) {
                retVal = false;
                done = true;
            } else {
                System.out.println("You must enter Y or N.");
            }
        } while (!done);

        return retVal;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regExPattern) {
        String input = "";
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            input = pipe.nextLine().trim();
            if (input.matches(regExPattern)) {
                done = true;
            } else {
                System.out.println("\nInput must match the pattern: " + regExPattern);
            }
        } while (!done);

        return input;
    }
}