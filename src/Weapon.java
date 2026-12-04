public class Weapon extends GameAsset {

    private String weaponType;
    private int damage;

    public Weapon(int id, String name, String description, double price,
                  String weaponType, int damage) {

        super(id, name, description, price);

        this.weaponType = weaponType;
        this.damage = damage;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nWeapon Type: " + weaponType +
                "\nDamage: " + damage;
    }
}
