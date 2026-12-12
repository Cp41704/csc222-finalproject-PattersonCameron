
public class Weapon extends GameAsset {

    private String weaponType;
    private int damage;

    public Weapon(int id, String name, String description, double goldPrice,
                  String weaponType, int damage) {

        super(id, name, description, goldPrice);

        this.weaponType = weaponType;
        this.damage = damage;
    }

    // Getter methods
    public String getWeaponType() {
        return weaponType;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nWeapon Type: " + weaponType +
                "\nDamage: " + damage;
    }
}
