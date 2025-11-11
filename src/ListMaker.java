import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {

    private static Scanner in = new Scanner(System.in);
    private static ArrayList<String> list = new ArrayList<>();
    private static boolean done = false;
    private static String cmd = "";
    private static String item = "";
    private static int pos = 0;

    public static void main(String[] args) {

        while (!done) {
            displayMenu();
            cmd = SafeInput.getRegExString(in, "Enter command [A/D/I/P/Q]", "[AaDdIiPpQq]");

            switch (cmd.toUpperCase()) {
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
                    printList();
                    break;
                case "Q":
                    if (SafeInput.getYNConfirm(in, "Are you sure you want to quit?")) {
                        done = true;
                    }
                    in.nextLine();
                    break;
            }
        }

        System.out.println("Goodbye!");
    }

    private static void displayMenu() {
        System.out.println("\n----------------------------");
        System.out.println("Current List:");
        if (list.isEmpty()) {
            System.out.println("[empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%2d: %s%n", i + 1, list.get(i));
            }
        }
        System.out.println("----------------------------");
        System.out.println("A - Add  | D - Delete");
        System.out.println("I - Insert | P - Print");
        System.out.println("Q - Quit");
        System.out.println("----------------------------");
    }

    private static void addItem() {
        item = SafeInput.getNonZeroLenString(in, "Enter item to add");
        list.add(item);
        System.out.println("Added: " + item);
    }

    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }
        pos = SafeInput.getRangedInt(in, "Enter item number to delete (1 - " + list.size() + ")", 1, list.size());
        in.nextLine();
        item = list.remove(pos - 1);
        System.out.println("Deleted: " + item);
    }

    private static void insertItem() {
        if (list.isEmpty()) {
            System.out.println("List is empty. Adding first item.");
            addItem();
            return;
        }
        pos = SafeInput.getRangedInt(in, "Enter position to insert (1 - " + (list.size() + 1) + ")", 1, list.size() + 1);
        in.nextLine();
        item = SafeInput.getNonZeroLenString(in, "Enter item to insert");
        list.add(pos - 1, item);
        System.out.println("Inserted: " + item + " at position " + pos);
    }

    private static void printList() {
        System.out.println("\n-------- LIST CONTENTS --------");
        if (list.isEmpty()) {
            System.out.println("[empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%2d: %s%n", i + 1, list.get(i));
            }
        }
        System.out.println("-------------------------------");
    }
}
