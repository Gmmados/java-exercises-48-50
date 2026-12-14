public class Main {
    public static void main(String[] args) {
        Book[] books = {
            new Book("Things Fall Apart"),
            new Book("The Old Man and the Sea"),
            new Book("Animal Farm")
        };

        System.out.println("Availability before borrowing:");
        displayBooks(books);

        books[1].borrowBook();

        System.out.println("Availability after borrowing:");
        displayBooks(books);
    }

    private static void displayBooks(Book[] books) {
        for (Book book : books) {
            String status = book.isAvailable() ? "Available" : "Borrowed";
            System.out.println(book.getTitle() + " - " + status);
        }
    }
}
