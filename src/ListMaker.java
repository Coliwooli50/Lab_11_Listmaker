import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * ListMaker - allows the user to create and manage a list of strings
 * @author Cole Morris
 */

public class ListMaker {

    private static ArrayList<String> lines = new ArrayList<>();
    static Scanner in = new Scanner(System.in);
    final static String MENU_PROMPT = "A - Add D - Delete I - Insert P - Print Q - Quit the program";
    public static void main(String[] args) {


        String cmd = "";

        /*
        A
        D
        I
        P
        Q
         */

        boolean done = false;

        do {
            showList();

            showMenu();

            cmd = Safeinput.getRegExString(in, "Enter menuchoice", "[AaDdIiPpQq]");
            cmd = cmd.toUpperCase();

            System.out.println();

            switch (cmd) {
                case "A":
                    System.out.println("You chose Add");
                    addItem();
                    break;

                case "D":

                    if (lines.size() == 0) {
                        System.out.println("The list is empty, nothing to delete");
                    } else {
                        int itemNum = Safeinput.getRangedInt(in, "Enter the item number to delete", 1, lines.size());

                        itemNum--;
                        String removedItem = lines.remove(itemNum);
                        System.out.println(removedItem + " was removed from the list.");
                    }
                    break; // prevent fall-through

                case "I":
                    String item = "";

                    if (lines.size() > 0) {

                        int itemNum = Safeinput.getRangedInt(in, "Enter the item location to insert", 1, lines.size());

                        itemNum--;
                        item = Safeinput.getNonZeroLenString(in, "Enter the item to insert into the list");
                        lines.add(itemNum, item);
                    } else {
                        item = Safeinput.getNonZeroLenString(in, "Enter the item to add to the list");
                        lines.add(item);
                    }
                    break; // prevent fall-through

                case "P":
                    System.out.println("You chose Print");
                    break;

                case "Q":
                    System.out.println("You chose Quit");
                    done = true;
                    break;

                default:
                    System.out.println("Invalid choice");

            }
        } while (!done);

        in.close();
    }
    private static void showList() {
        if (lines.size() == 0) {
            System.out.println("The list is empty");
            return;
        } else {
            for (int l = 0; l < lines.size(); l++)
            {
                System.out.printf("%2d %-75s\n", l + 1, lines.get(l));
            }
        }
        System.out.println("\n-------------------------");
    }
    private static void showMenu() {

        System.out.println("--------------------------");
        System.out.println(MENU_PROMPT);
        System.out.println("--------------------------");
    }

    private static void addItem() {

        String item = Safeinput.getNonZeroLenString(in, "Enter the item to add to the list: ");
                lines.add(item);
    }
}