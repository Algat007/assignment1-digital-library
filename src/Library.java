public class Library {

    private String name;
    private String address;
    private Book[] books;
    private int bookCount;

    public Library(String name, String address, int capacity) {
        setName(name);
        setAddress(address);
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.books = new Book[capacity];
        this.bookCount = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Library name cannot be empty");
        }
        this.name = name.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty");
        }
        this.address = address.trim();
    }

    public int getBookCount() {
        return bookCount;
    }

    public boolean addBook(Book book) {
        if (book == null) {
            return false;
        }
        if (bookCount >= books.length) {
            System.out.println("Library is full, cannot add \"" + book.getTitle() + "\"");
            return false;
        }
        books[bookCount] = book;
        bookCount++;
        return true;
    }

    public Book findByTitle(String title) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                return books[i];
            }
        }
        return null;
    }

    public int countAvailable() {
        int count = 0;
        for (int i = 0; i < bookCount; i++) {
            if (books[i].isAvailable()) {
                count++;
            }
        }
        return count;
    }

    public Book getOldestBook() {
        if (bookCount == 0) {
            return null;
        }
        Book oldest = books[0];
        for (int i = 1; i < bookCount; i++) {
            if (books[i].isOlderThan(oldest)) {
                oldest = books[i];
            }
        }
        return oldest;
    }

    public void printBooks() {
        System.out.println("Books in " + name + ":");
        for (int i = 0; i < bookCount; i++) {
            System.out.println("  " + (i + 1) + ". " + books[i]);
        }
    }

    @Override
    public String toString() {
        return "Library{name='" + name + "', address='" + address + "', books=" + bookCount
                + ", available=" + countAvailable() + "}";
    }
}
