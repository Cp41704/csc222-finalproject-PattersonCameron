
import java.util.ArrayList;
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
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
            System.out.println("4. Search Assets by ID");
            System.out.println("5. Export Inventory to CSV");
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

                case "4":
                    searchAssets(scanner, inventory);
                    break;

                case "5":
                    exportToCSV(inventory);
                    break;

                case "0":
                    running = false;
                    System.out.println("Exiting Morvane Asset Manager...");
                    break;

                default:
                    System.out.println("Invalid option. Please select a valid menu option.");
            }
        }

        scanner.close();
    }

    // Read and validate integer input
    private static int readInt(Scanner scanner, String prompt) {

        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID or number. Please enter a valid whole number.");
            }
        }
    }

    // Read and validate decimal input
    private static double readDouble(Scanner scanner, String prompt) {

        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                double value = Double.parseDouble(input);

                if (Double.isFinite(value) && value >= 0) {
                    return value;
                }

                System.out.println("Please enter a valid non-negative amount.");

            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid amount.");
            }
        }
    }

    // Add a new weapon
    private static void addWeapon(
            Scanner scanner, ArrayList<GameAsset> inventory) {

        System.out.println("\n--- ADD NEW WEAPON ---");

        int id = readInt(scanner, "Enter Asset ID: ");

        if (id <= 0 || idExists(id, inventory)) {
            System.out.println("Invalid or duplicate ID. Please use a unique positive ID.");
            return;
        }

        System.out.print("Enter Weapon Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Description: ");
        String description = scanner.nextLine();

        double goldPrice = readDouble(scanner, "Enter Price in Gold: ");

        System.out.print("Enter Weapon Type: ");
        String weaponType = scanner.nextLine();

        int damage = readInt(scanner, "Enter Damage: ");

        Weapon weapon = new Weapon(
                id, name, description, goldPrice, weaponType, damage);

        inventory.add(weapon);

        System.out.println("\nWeapon successfully added!");
    }

    // Add a new armor piece
    private static void addArmor(
            Scanner scanner, ArrayList<GameAsset> inventory) {

        System.out.println("\n--- ADD NEW ARMOR ---");

        int id = readInt(scanner, "Enter Asset ID: ");

        if (id <= 0 || idExists(id, inventory)) {
            System.out.println("Invalid or duplicate ID. Please use a unique positive ID.");
            return;
        }

        System.out.print("Enter Armor Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Description: ");
        String description = scanner.nextLine();

        double goldPrice = readDouble(scanner, "Enter Price in Gold: ");

        System.out.print("Enter Armor Type: ");
        String armorType = scanner.nextLine();

        int defenseRating = readInt(scanner, "Enter Defense Rating: ");

        Armor armor = new Armor(
                id, name, description, goldPrice, armorType, defenseRating);

        inventory.add(armor);

        System.out.println("\nArmor successfully added!");
    }

    // Check whether an asset ID already exists
    private static boolean idExists(
            int id, ArrayList<GameAsset> inventory) {

        for (GameAsset asset : inventory) {
            if (asset.getId() == id) {
                return true;
            }
        }

        return false;
    }

    // Display all stored assets
    private static void viewAllAssets(ArrayList<GameAsset> inventory) {

        System.out.println("\n--- MORVANE ASSET INVENTORY ---");

        if (inventory.isEmpty()) {
            System.out.println("No assets currently in inventory.");
            return;
        }

        for (GameAsset asset : inventory) {
            System.out.println("\n" + asset);
            System.out.println("----------------------------------------");
        }

        System.out.println("Total Assets: " + inventory.size());
    }

    // Search for an asset by ID
    private static void searchAssets(
            Scanner scanner, ArrayList<GameAsset> inventory) {

        System.out.println("\n--- SEARCH ASSETS ---");

        int searchId = readInt(scanner, "Enter Asset ID: ");

        boolean found = false;

        for (GameAsset asset : inventory) {

            if (asset.getId() == searchId) {

                System.out.println("\nAsset Found!");
                System.out.println(asset);

                found = true;
            }
        }

        if (!found) {
            System.out.println("No asset found with ID: " + searchId);
        }
    }

    // Export inventory to CSV
    private static void exportToCSV(ArrayList<GameAsset> inventory) {

        if (inventory.isEmpty()) {
            System.out.println("\nNo assets available to export.");
            return;
        }

        try (PrintWriter writer = new PrintWriter(
                new FileWriter("inventory.csv"))) {

            // CSV header matching the website inventory layout
            writer.println(
                    "Asset Type,Asset ID,Name,Description,Gold Price,Category,Stats");

            for (GameAsset asset : inventory) {

                String assetType;
                String category;
                String stats;

                if (asset instanceof Weapon) {

                    Weapon weapon = (Weapon) asset;

                    assetType = "Weapon";
                    category = weapon.getWeaponType();
                    stats = "Damage: " + weapon.getDamage();

                } else if (asset instanceof Armor) {

                    Armor armor = (Armor) asset;

                    assetType = "Armor";
                    category = armor.getArmorType();
                    stats = "Defense: " + armor.getDefenseRating();

                } else {
                    continue;
                }

                writer.println(
                        csvValue(assetType) + "," +
                                asset.getId() + "," +
                                csvValue(asset.getName()) + "," +
                                csvValue(asset.getDescription()) + "," +
                                String.format(Locale.US, "%.2f", asset.getGoldPrice()) + "," +
                                csvValue(category) + "," +
                                csvValue(stats)
                );
            }

            System.out.println("\nInventory successfully exported!");
            System.out.println("File created: inventory.csv");
            System.out.println("Total assets exported: " + inventory.size());

        } catch (IOException e) {

            System.out.println("\nError exporting inventory: " + e.getMessage());
        }
    }

    // Protect CSV values containing commas, quotes, or line breaks
    private static String csvValue(String value) {

        if (value == null) {
            return "";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
