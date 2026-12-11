public class ProductBST {
    private ProductNode root;

    public boolean isEmpty() {
        return root == null;
    }

    public boolean insert(Product product) {
        // If product already exist
        if (search(product.getId()) != null) {
            return false;
        }
        root = insertRecursive(root, product);
        return true;
    }

    private ProductNode insertRecursive(ProductNode current, Product product) {

        if (current == null) {
            return new ProductNode(product);
        }

        if (product.getId() < current.data.getId()) {
            current.left = insertRecursive(current.left, product);
        }

        else {
            current.right = insertRecursive(current.right, product);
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

    public void inOrder() {
    if (root == null) {
        System.out.println("No products available!");
        return;
    }

    inOrderRecursive(root);
    System.out.println("-------------------------------------------------------------");
}

    private void inOrderRecursive(ProductNode n) {
        if (n == null) {
            return;
        }

        inOrderRecursive(n.left);
        n.data.displayProductRow();
        inOrderRecursive(n.right);
    }

    public boolean delete(int id) {
        if (search(id) == null) {
            return false;
        }

        root = deleteRecursive(root, id);
        return true;
    }

    private ProductNode deleteRecursive(ProductNode current, int id) {
        if (current == null) {
            return null;
        }

        if (id < current.data.getId()) {
            current.left = deleteRecursive(current.left, id);
        }

        else if (id > current.data.getId()) {
            current.right = deleteRecursive(current.right, id);
        }

        else {
            // Zero child 
            if (current.left == null && current.right == null) {
                return null;
            }

            else if (current.left == null) {
                return current.right;
            }

            else if(current.right == null) {
                return current.left;
            }

            else {
                ProductNode successor = current.right;
                while (successor.left != null) {
                    successor = successor.left;
                }
                current.data = successor.data;
                current.right = deleteRecursive(current.right, successor.data.getId());
            }
        }
        return current;
    }

}

