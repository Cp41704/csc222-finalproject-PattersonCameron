public class GameAsset {

    private int id;
    private String name;
    private String description;
    private double price;

    public GameAsset(int id, String name, String description, double price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Asset ID: " + id +
                "\nName: " + name +
                "\nDescription: " + description +
                "\nPrice: $" + price;
    }
}