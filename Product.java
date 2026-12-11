public class Product {

    // Private attributes of Product
    private int id;
    private String name;
    private double price;
    private int stock;

    // Constructor
    Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void displayProduct() {
        System.out.println("\n>> Product Details <<");
        System.out.println("---------------------");
        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Product Price: " + price);
        System.out.println("Available Stock: " + stock);
        System.out.println("---------------------\n");
    }

    public static void displayTableHeader() {
        System.out.println("-------------------------------------------------------------");
        System.out.printf("%-10s %-20s %-12s %-10s%n", "ID", "Product Name", "Price", "Stock");
        System.out.println("-------------------------------------------------------------");
    }

    public void displayProductRow() {
        System.out.printf("%-10d %-20s %-12.2f %-10d%n", id, name, price, stock);
    }
}
