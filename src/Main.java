public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        // Product 1: no-argument constructor + setters
        products[0] = new Product();
        products[0].setName("Smartphone");
        products[0].setCategory("Electronics");
        products[0].setPrice(320000.0);

        // Product 2: parameterized constructor
        products[1] = new Product("Desk Lamp", "Home", 12500.0);

        // Product 3: no-argument constructor + setters
        products[2] = new Product();
        products[2].setName("Fountain Pen");
        products[2].setCategory("Stationery");
        products[2].setPrice(4800.0);

        // Product 4: parameterized constructor
        products[3] = new Product("Running Shoes", "Sports", 42000.0);

        // Product 5: parameterized constructor
        products[4] = new Product("Coffee Maker", "Appliances", 67000.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}
