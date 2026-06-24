
public class LinearSearch {

    public static Book search(Book[] books,
            String title) {

        for (int i = 0; i < books.length; i++) {

            if (books[i].title.equalsIgnoreCase(title)) {

                return books[i];
            }
        }

        return null;
    }

}
