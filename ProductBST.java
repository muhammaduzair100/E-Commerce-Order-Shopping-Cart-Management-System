public class ProductBST {
    private ProductNode root;

    public void insert(Product product) {
        root = insertRecursive(root, product);
    }

    private ProductNode insertRecursive(ProductNode current, Product product) {

        if (current == null) {
            return new ProductNode(product);
        }

        if (product.getId() < current.data.getId()) {
            current.left = insertRecursive(current.left, product);
        }

        else if (product.getId() > current.data.getId()) {
            current.right = insertRecursive(current.right, product);
        }

        else {
            System.out.println("Product ID already exists!");
        }

        return current;
    }

    public Product search(int id) {
        return searchRecursive(root, id);
    }

    private Product searchRecursive(ProductNode current, int id) {
        if (current == null) {
            return null;
        }

        if (id == current.data.getId()) {
            return current.data;
        }

        else if (id < current.data.getId()) {
            return searchRecursive(current.left, id);
        }

        else {
            return searchRecursive(current.right, id);
        }
    }

    public boolean updateName(int id, String name) {
        Product p = search(id);
        if (p != null) {
            p.setName(name);
            return true;
        }
        return false;
    }
    public boolean updatePrice(int id, double price) {
        Product p = search(id);
        if (p != null) {
            p.setPrice(price);
            return true;
        }
        return false;
    }
    public boolean updateStock(int id, int stock) {
        Product p = search(id);
        if (p != null) {
            p.setStock(stock);
            return true;
        }
        return false;
    }


}

