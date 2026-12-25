public class Product {
    // Shared by all Product objects: the next ID to hand out
    private static int idGenerator = 1;

    private int id;
    private String name;
    private String category;
    private double price;

    // No-argument constructor
    public Product() {
        this.id = idGenerator;
        idGenerator++;
    }

    // Parameterized constructor
    public Product(String name, String category, double price) {
        this.id = idGenerator;
        idGenerator++;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    // Setters (no setter for id: IDs are generated automatically)
    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Category: " + category + ", Price: " + price;
    }
}
