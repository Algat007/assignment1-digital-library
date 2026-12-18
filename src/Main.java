public class Main {

    public static void main(String[] args) {
        // creating books
        Book b1 = new Book("Abai Zholy", "Mukhtar Auezov", "978-601-7023-01-2", 1942);
        Book b2 = new Book("Clean Code", "Robert C. Martin", "978-0132350884", 2008);
        Book b3 = new Book("1984", "George Orwell", "978-0451524935", 1949);
        Book b4 = new Book("Head First Java", "Kathy Sierra", "978-0596009205", 2005);
        Book b5 = new Book("The Little Prince", "Antoine de Saint-Exupery", "978-0156012195", 1943);

        Library library = new Library("AITU Library", "Mangilik El 55/11, Astana", 10);
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);
        library.addBook(b4);
        library.addBook(b5);

        System.out.println(library);
        library.printBooks();

        // creating users
        LibraryUser u1 = new LibraryUser("Aliya Nurlanovna", "U001");
        LibraryUser u2 = new LibraryUser("Dias Serikov", "U002");

        System.out.println("\n--- Borrowing ---");
        u1.borrowBook(b2);
        u1.borrowBook(b4);
        u2.borrowBook(b2); // already taken
        u2.borrowBook(library.findByTitle("1984"));

        System.out.println();
        System.out.println(u1);
        System.out.println(u2);
        System.out.println(library);

        System.out.println("\n--- Returning ---");
        u1.returnBook(b2);
        u2.returnBook(b1); // he doesn't have it
        System.out.println(u1);
        System.out.println(library);

        System.out.println("\n--- Comparing books ---");
        compareByYear(b1, b2);
        compareByYear(b3, b5);
        System.out.println("Oldest book: " + library.getOldestBook());

        System.out.println("\n--- Comparing users ---");
        if (u1.getBorrowedCount() > u2.getBorrowedCount()) {
            System.out.println(u1.getName() + " has more books than " + u2.getName());
        } else if (u1.getBorrowedCount() < u2.getBorrowedCount()) {
            System.out.println(u2.getName() + " has more books than " + u1.getName());
        } else {
            System.out.println(u1.getName() + " and " + u2.getName() + " have the same number of books");
        }

        System.out.println("\n--- Setters ---");
        b3.setTitle("Nineteen Eighty-Four");
        System.out.println("Changed title: " + b3);
        try {
            b3.setYear(3000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void compareByYear(Book a, Book b) {
        if (a.isOlderThan(b)) {
            System.out.println("\"" + a.getTitle() + "\" (" + a.getYear() + ") is older than \""
                    + b.getTitle() + "\" (" + b.getYear() + ")");
        } else if (b.isOlderThan(a)) {
            System.out.println("\"" + b.getTitle() + "\" (" + b.getYear() + ") is older than \""
                    + a.getTitle() + "\" (" + a.getYear() + ")");
        } else {
            System.out.println("Both books were published in " + a.getYear());
        }
    }
}
