public class ProductMenu {

    ProductBST tree = new ProductBST();

    public static void main(String[] args) {
        ProductMenu menu = new ProductMenu();
        while (true) {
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
                    System.out.println("Coming soon...");
                    pressToContinue();
                    break;
                case 4:
                    menu.updateProduct();
                    pressToContinue();
                    break;
                case 5:
                    System.out.println("Coming soon...");
                    pressToContinue();
                    break;
                case 0:
                    System.out.println("Program has been finished successfully...");
                    return;
                default:
                    System.out.println("Invalid choice...");
            }
        }
    }

    public static void pressToContinue() {
        System.out.print("Press Enter to continue...");
        InputHelper.getString("");
    }

    private void insertProduct() {
        int id = InputHelper.getInt("Enter Product Id: ");
        String name = InputHelper.getString("Enter Product name: ");
        double price = InputHelper.getDouble("Enter Product Price: ");
        int stock = InputHelper.getInt("Enter Product stock quantity: ");
        Product p = new Product(id, name, price, stock);
        tree.insert(p);
        System.out.println("\nProduct has been added successfully...");
    }

    private void searchProduct() {
        int id = InputHelper.getInt("Enter Product Id: ");
        Product p = tree.search(id);
        if (p != null) {
            p.displayProduct();
        } else {
            System.out.println("\nProduct not found...");
        }

    }

    private void updateProduct() {
        int id = InputHelper.getInt("Enter Product Id: ");
        Product p = tree.search(id);
        if (p != null) {
            p.displayProduct();
            while (true) {
                System.out.println("--------------");
                System.out.println("Update Product");
                System.out.println("--------------\n");
                System.out.println("1- Update Product Name");
                System.out.println("2- Update Product Price");
                System.out.println("3- Update Product Stock");
                System.out.println("0- Return\n");
                int choice = InputHelper.getInt("Enter your choice: ");

                switch (choice) {
                    case 1:
                        String name = InputHelper.getString("\nEnter Product name: ");
                        tree.updateName(id, name);
                        break;
                    case 2:
                        double price = InputHelper.getDouble("\nEnter Product Price: ");
                        tree.updatePrice(id, price);
                        break;
                    case 3:
                        int stock = InputHelper.getInt("\nEnter Product stock quantity: ");
                        tree.updateStock(id, stock);
                        break;
                    case 0:
                        return;
                    default:
                        System.out.println("Invalid choice...");
                }
                System.out.println("\nProduct has been updated successfully...\n");
            } 
        }

        else {
            System.out.println("\nProduct not found...");
        }
    }
}