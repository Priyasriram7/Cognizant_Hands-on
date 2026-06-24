
public class Main {

    public static void main(String[] args) {

        Book[] books = {
            new Book(101,
            "Algorithms",
            "Thomas"),
            new Book(102,
            "C++",
            "Bjarne"),
            new Book(103,
            "DBMS",
            "Navathe"),
            new Book(104,
            "Java",
            "Herbert"),
            new Book(105,
            "Python",
            "Eric")
        };

        System.out.println("Linear Search");

        Book result1
                = LinearSearch.search(
                        books,
                        "Java");

        System.out.println(result1);

        System.out.println();

        System.out.println("Binary Search");

        Book result2
                = BinarySearch.search(
                        books,
                        "Java");

        System.out.println(result2);

    }

}
