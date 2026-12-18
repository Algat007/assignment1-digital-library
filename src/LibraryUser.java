public class LibraryUser {

    private static final int MAX_BOOKS = 3;

    private String name;
    private String userId;
    private Book[] borrowedBooks;
    private int borrowedCount;

    public LibraryUser(String name, String userId) {
        setName(name);
        setUserId(userId);
        this.borrowedBooks = new Book[MAX_BOOKS];
        this.borrowedCount = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name.trim();
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be empty");
        }
        this.userId = userId.trim();
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public boolean borrowBook(Book book) {
        if (book == null || !book.isAvailable()) {
            System.out.println(name + " cannot borrow this book (not available).");
            return false;
        }
        if (borrowedCount >= MAX_BOOKS) {
            System.out.println(name + " already has " + MAX_BOOKS + " books.");
            return false;
        }
        borrowedBooks[borrowedCount] = book;
        borrowedCount++;
        book.setAvailable(false);
        System.out.println(name + " borrowed \"" + book.getTitle() + "\"");
        return true;
    }

    public boolean returnBook(Book book) {
        for (int i = 0; i < borrowedCount; i++) {
            if (borrowedBooks[i] == book) {
                // shift the rest of the array to the left
                for (int j = i; j < borrowedCount - 1; j++) {
                    borrowedBooks[j] = borrowedBooks[j + 1];
                }
                borrowedBooks[borrowedCount - 1] = null;
                borrowedCount--;
                book.setAvailable(true);
                System.out.println(name + " returned \"" + book.getTitle() + "\"");
                return true;
            }
        }
        System.out.println(name + " does not have this book.");
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LibraryUser{name='").append(name).append("', id='").append(userId)
          .append("', books=").append(borrowedCount).append("/").append(MAX_BOOKS).append("}");
        for (int i = 0; i < borrowedCount; i++) {
            sb.append("\n    - ").append(borrowedBooks[i].getTitle());
        }
        return sb.toString();
    }
}
