
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Store all game assets in one collection
        ArrayList<GameAsset> inventory = new ArrayList<>();

        boolean running = true;

        while (running) {

            System.out.println("\n========================================");
            System.out.println("             TOKENN STUDIOS");
            System.out.println("          MORVANE ASSET MANAGER");
            System.out.println("========================================");
            System.out.println("1. Add New Weapon");
            System.out.println("2. Add New Armor");
            System.out.println("3. View All Assets");
            System.out.println("0. Exit");
            System.out.println("========================================");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    addWeapon(scanner, inventory);
                    break;

                case "2":
                    addArmor(scanner, inventory);
                    break;

                case "3":
                    viewAllAssets(inventory);
                    break;

                case "0":
                    running = false;
                    System.out.println("Exiting Morvane Asset Manager...");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }

    // Add a new weapon to the inventory
    private static void addWeapon(
            Scanner scanner, ArrayList<GameAsset> inventory) {

        System.out.println("\n--- ADD NEW WEAPON ---");

        System.out.print("Enter Asset ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Weapon Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Description: ");
        String description = scanner.nextLine();

        System.out.print("Enter Price in Gold: ");
        double goldPrice = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter Weapon Type: ");
        String weaponType = scanner.nextLine();

        System.out.print("Enter Damage: ");
        int damage = Integer.parseInt(scanner.nextLine());

        Weapon weapon = new Weapon(
                id, name, description, goldPrice, weaponType, damage);

        inventory.add(weapon);

        System.out.println("\nWeapon successfully added!");
    }

    // Add a new armor piece to the inventory
    private static void addArmor(
            Scanner scanner, ArrayList<GameAsset> inventory) {

        System.out.println("\n--- ADD NEW ARMOR ---");

        System.out.print("Enter Asset ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Armor Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Description: ");
        String description = scanner.nextLine();

        System.out.print("Enter Price in Gold: ");
        double goldPrice = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter Armor Type: ");
        String armorType = scanner.nextLine();

        System.out.print("Enter Defense Rating: ");
        int defenseRating = Integer.parseInt(scanner.nextLine());

        Armor armor = new Armor(
                id, name, description, goldPrice, armorType, defenseRating);

        inventory.add(armor);

        System.out.println("\nArmor successfully added!");
    }

    // Display all assets currently stored
    private static void viewAllAssets(ArrayList<GameAsset> inventory) {

        System.out.println("\n--- MORVANE ASSET INVENTORY ---");

        if (inventory.isEmpty()) {
            System.out.println("No assets currently in inventory.");
            return;
        }

        for (GameAsset asset : inventory) {
            System.out.println("\n" + asset);
        }

        System.out.println("\nTotal Assets: " + inventory.size());
    }
}
