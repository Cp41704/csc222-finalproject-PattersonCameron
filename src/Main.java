public class Main {

    public static void main(String[] args) {

        // Create a sample weapon
        Weapon sword = new Weapon(
                101,
                "Iron Longsword",
                "A standard forged longsword.",
                125.00,
                "Sword",
                45
        );

        // Create a sample armor piece
        Armor chestplate = new Armor(
                201,
                "Steel Chestplate",
                "Heavy steel chest armor.",
                200.00,
                "Heavy Armor",
                80
        );

        // Display Tokenn Studios inventory
        System.out.println("===== TOKENN STUDIOS =====");
        System.out.println("GAME ASSET INVENTORY\n");

        System.out.println("--- WEAPON ---");
        System.out.println(sword);

        System.out.println("\n--- ARMOR ---");
        System.out.println(chestplate);
    }
}