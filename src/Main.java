//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Item> inventory = new ArrayList<>();

        String itemName = "";

        boolean running = true;

        while (running) {

            System.out.println("=== WhereIsIt ===");
            System.out.println();

            System.out.println("1. Add Item");
            System.out.println("2. Search Item");
            System.out.println("3. View Inventory");
            System.out.println("4. Remove Item");
            System.out.println("5. Exit");
            System.out.println();

            System.out.print("Choose an option: ");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                System.out.print("Enter item name:  ");
                String name = input.nextLine();

                System.out.print("Enter location: ");
                String location = input.nextLine();

                System.out.print("Enter box: ");
                String box = input.nextLine();

                Item item = new Item();

                item.name = name;
                item.location = location;
                item.box = box;

                inventory.add(item);

                System.out.println("Item added!");

            }

            if (choice == 2) {

                System.out.println("Enter item to search:  ");
                String searchTerm = input.nextLine();

                boolean found = false;

                for (Item item : inventory) {

                    if (item.name.equalsIgnoreCase(searchTerm)) {

                        System.out.println("Item: " + item.name);
                        System.out.println("Location: " + item.location);
                        System.out.println("Box: " + item.box);

                        found = true;

                    } //if inventory
                } //for inventory
                System.out.println();
                if (!found) {
                    System.out.println("Not found");
                } //if not found
            } // if choice 2

            if (choice == 3) {

                System.out.println("\nInventory");

                for (Item item : inventory) {

                    System.out.println("================================");
                    System.out.println("Item: " + item.name);
                    System.out.println("Location: " + item.location);
                    System.out.println("Box " + item.box);
                    System.out.println("================================");

                    System.out.println();

                } // for inventory
                System.out.println();
            } //if choice 3

            if (choice == 4) {

                System.out.print("Enter item to remove: ");
                String removeItem = input.nextLine();

                boolean removed = false;

                for (int i = 0; i <inventory.size(); i++) {

                    if (inventory.get(i).name.equalsIgnoreCase(removeItem)) {

                        inventory.remove(i);
                        System.out.println("Item removed.");
                        removed = true;

                        break;
                    } // if remove item
                } //for if choice 4

            if (!removed) {
                System.out.println("Item not found.");
            } // if not removed
                System.out.println();
            }//if choice 4

            if (choice == 5) {
                running =false;
                System.out.println("Goodbye!");

            } //if choice 5

        } //while running
    } //static void main
} //main class