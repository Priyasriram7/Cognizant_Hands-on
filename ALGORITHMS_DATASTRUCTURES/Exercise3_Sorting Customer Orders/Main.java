
public class Main {

    public static void main(String[] args) {

        Order[] orders = {
            new Order(101,
            "Priya",
            3500),
            new Order(102,
            "Arun",
            1200),
            new Order(103,
            "Kiran",
            5500),
            new Order(104,
            "Ravi",
            2200)
        };

        QuickSort.quickSort(orders,
                0,
                orders.length - 1);

        System.out.println("Sorted Orders:");

        for (Order o : orders) {

            System.out.println(o);
        }

    }

}
