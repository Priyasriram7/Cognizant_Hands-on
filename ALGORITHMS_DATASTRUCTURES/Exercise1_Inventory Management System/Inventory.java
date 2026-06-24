
import java.util.HashMap;

public class Inventory {

    private HashMap<Integer, Product> products;

    public Inventory() {
        products = new HashMap<>();
    }

    public void addProduct(Product product) {

        products.put(product.getProductId(),
                product);

        System.out.println("Product Added");
    }

    public void updateProduct(int id,
            int quantity,
            double price) {

        Product p = products.get(id);

        if (p != null) {

            p.setQuantity(quantity);
            p.setPrice(price);

            System.out.println("Product Updated");
        } else {

            System.out.println("Product Not Found");
        }
    }

    public void deleteProduct(int id) {

        if (products.remove(id) != null) {

            System.out.println("Product Deleted");
        } else {

            System.out.println("Product Not Found");
        }
    }

    public void displayProducts() {

        for (Product p : products.values()) {

            System.out.println(p);
        }
    }

}
