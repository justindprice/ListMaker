import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {
    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        boolean done = false;
        String menuPrompt = "Select an option: A - Add, D - Delete, I - Insert, P - Print, Q - Quit";

        do {
            displayList();
            // Gets a validated menu choice from the user using RegEx [cite: 46, 47]
            String cmd = SafeInput.getRegExString(in, menuPrompt, "[AaDdIiPpQq]").toUpperCase();

            switch (cmd) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":
                    // The list is already displayed at the top of the loop, but we can explicitly show it here too if desired.
                    System.out.println("Printing current list...");
                    break;
                case "Q":
                    done = quitProgram();
                    break;
            }
        } while (!done); // The Loop awaits user input until the Quit command is issued [cite: 38]
    }

    private static void displayList() {
        System.out.println("\n========================================");
        if (list.isEmpty()) {
            System.out.println("The list is currently empty.");
        } else {
            // Displays a numbered version of the list [cite: 44]
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%d. %s\n", i + 1, list.get(i));
            }
        }
        System.out.println("========================================\n");
    }

    private static void addItem() {
        String item = SafeInput.getString(in, "Enter the item to add");
        list.add(item); // Adds an item to the end of the list [cite: 40]
        System.out.println("Item added.");
    }

    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("Nothing to delete. The list is empty.");
            return;
        }
        // Uses getRangedInt to get the item number to delete [cite: 49]
        int index = SafeInput.getRangedInt(in, "Enter the item number to delete", 1, list.size());
        list.remove(index - 1);
        System.out.println("Item deleted.");
    }

    private static void insertItem() {
        if (list.isEmpty()) {
            System.out.println("The list is empty. Adding item as the first element.");
            addItem();
            return;
        }
        int index = SafeInput.getRangedInt(in, "Enter the location number to insert at", 1, list.size() + 1);
        String item = SafeInput.getString(in, "Enter the item to insert");
        list.add(index - 1, item); // Uses overloaded add method to insert at specific index [cite: 24, 25]
        System.out.println("Item inserted.");
    }

    private static boolean quitProgram() {
        // Uses getYNConfirm method for the quit prompt [cite: 50]
        return SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
    }
}