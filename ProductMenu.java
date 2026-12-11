public class ProductMenu {

    // Create Binary Search Tree Object
    ProductBST tree = new ProductBST();

    // Main program execution starts here
    public static void main(String[] args) {

        ProductMenu menu = new ProductMenu();

        while (true) {
            menu.productMenuScreen();

            int choice = InputHelper.getInt("Enter your choice: ");
            System.out.println();

            switch (choice) {
                case 1:
                    menu.insertProduct();
                    pressToContinue();
                    break;

                case 2:
                    menu.searchProduct();
                    pressToContinue();
                    break;

                case 3:
                    menu.displayAllProducts();
                    pressToContinue();
                    break;

                case 4:
                    menu.updateProduct();
                    pressToContinue();
                    break;

                case 5:
                    menu.deleteProduct();
                    pressToContinue();
                    break;

                case 0:
                    System.out.println("Program has been finished successfully...");
                    return;

                default:
                    System.out.println("Invalid choice...");
                    pressToContinue();
            }
        }
    }

    // Case 1: Insert Product in BST
    private void insertProduct() {

        // Take user input
        int id = InputHelper.getInt("Enter Product Id: ");

        // If product id exist then return
        if (tree.search(id) != null) {
            System.out.println("\nProduct ID already exists!");
            return;
        }

        String name = InputHelper.getString("Enter Product name: ");
        double price = InputHelper.getDouble("Enter Product Price: ");
        int stock = InputHelper.getInt("Enter Product stock quantity: ");

        // Create an instance of product 
        Product p = new Product(id, name, price, stock);

        // Insert the product in the BST
        if (tree.insert(p)) {
            System.out.println("\nProduct has been added successfully...");
        } 
        else {
            System.out.println("\nProduct could not be added...");
        }
    }

    // Case 2: Search Product from BST and display it
    private void searchProduct() {

        // Take product id from user
        int id = InputHelper.getInt("Enter Product Id: ");

        // Search product in BST
        Product p = tree.search(id);

        // If product exist in BST
        if (p != null) {
            p.displayProduct();
        } 
        // If product does not exist in BST
        else {
            System.out.println("\nProduct not found...");
        }

    }

    // Case 3: Display all products
    private void displayAllProducts() {
        Product.displayTableHeader();
        tree.inOrder();
    }

    // Case 4: Update product
    private void updateProduct() {
        int id = InputHelper.getInt("Enter Product Id: ");
        Product p = tree.search(id);
        if (p != null) {
            p.displayProduct();
            while (true) {
                System.out.println("\n--------------------");
                System.out.println(">> Update Product <<");
                System.out.println("--------------------\n");
                System.out.println("1- Update Product Name");
                System.out.println("2- Update Product Price");
                System.out.println("3- Update Product Stock");
                System.out.println("0- Return\n");
                int choice = InputHelper.getInt("Enter your choice: ");

                switch (choice) {
                    case 1:
                        String name = InputHelper.getString("\nEnter Product name: ");
                        p.setName(name);
                        System.out.println("\nProduct has been updated successfully...\n");
                        pressToContinue();
                        break;
                    case 2:
                        double price = InputHelper.getDouble("\nEnter Product Price: ");
                        p.setPrice(price);
                        System.out.println("\nProduct has been updated successfully...\n");
                        pressToContinue();
                        break;
                    case 3:
                        int stock = InputHelper.getInt("\nEnter Product stock quantity: ");
                        p.setStock(stock);
                        System.out.println("\nProduct has been updated successfully...\n");
                        pressToContinue();
                        break;
                    case 0:
                        return;
                    default:
                        System.out.println("Invalid choice...");
                        pressToContinue();
                }
            } 
        }

        else {
            System.out.println("\nProduct not found...");
        }
    }

    // Case 5: Delete a product from BST
    private void deleteProduct() {
        int id = InputHelper.getInt("Enter Product Id: ");
        boolean result = tree.delete(id);
        if (result) {
            System.out.println("Product has been deleted successfully.");
        }
        else {
            System.out.println("Product not found.");
        }
    }

    // Product Menu Screen
    private void productMenuScreen() {
        System.out.println("\n--------------------------------------");
        System.out.println(">>>        Product Management      <<<");
        System.out.println("--------------------------------------");

        System.out.println();
        System.out.println("1- Add a Product");
        System.out.println("2- Search a Product");
        System.out.println("3- Display all Products");
        System.out.println("4- Update a Product");
        System.out.println("5- Delete a Product");
        System.out.println("0- Exit");
        System.out.println();
    }

    // Helper function to make pause after give output
    public static void pressToContinue() {
        System.out.print("Press Enter to continue...");
        InputHelper.getString("");
    }

}