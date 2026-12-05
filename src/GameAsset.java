
public class GameAsset {

    private int id;
    private String name;
    private String description;
    private double goldPrice;

    public GameAsset(int id, String name, String description, double goldPrice) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.goldPrice = goldPrice;
    }

    @Override
    public String toString() {
        return "Asset ID: " + id +
                "\nName: " + name +
                "\nDescription: " + description +
                "\nPrice: " + goldPrice + " Gold";
    }
}
