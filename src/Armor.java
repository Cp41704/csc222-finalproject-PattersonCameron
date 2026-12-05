public class Armor extends GameAsset {

    private String armorType;
    private int defenseRating;

    public Armor(int id, String name, String description, double goldPrice,
                 String armorType, int defenseRating) {

        super(id, name, description, goldPrice);

        this.armorType = armorType;
        this.defenseRating = defenseRating;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nArmor Type: " + armorType +
                "\nDefense Rating: " + defenseRating;
    }
}