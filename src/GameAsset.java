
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

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getGoldPrice() {
        return goldPrice;
    }

    @Override
    public String toString() {
        return "Asset ID: " + id +
                "\nName: " + name +
                "\nDescription: " + description +
                "\nPrice: " + goldPrice + " Gold";
    }
}
