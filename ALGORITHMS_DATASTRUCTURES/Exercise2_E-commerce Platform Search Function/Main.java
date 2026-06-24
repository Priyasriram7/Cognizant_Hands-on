
public class Main {

    public static void main(String[] args) {

        Product[] products = {
            new Product(101, "Laptop", "Electronics"),
            new Product(102, "Mouse", "Electronics"),
            new Product(103, "Shoes", "Fashion"),
            new Product(104, "Watch", "Accessories"),
            new Product(105, "Bag", "Fashion")
        };

        Product result1
                = LinearSearch.search(products,
                        104);

        System.out.println("Linear Search:");

        System.out.println(result1);

        Product result2
                = BinarySearch.search(products,
                        104);

        System.out.println();

        System.out.println("Binary Search:");

        System.out.println(result2);

    }

}
