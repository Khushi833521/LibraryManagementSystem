public class Main {
    public static void main(String[] args) {

        Library lib = new Library();

        lib.addBook(new Book(1, "Java Basics"));
        lib.addBook(new Book(2, "Python Fundamentals"));

        lib.showBooks();

        lib.issueBook(1);
        lib.showBooks();

        lib.returnBook(1);
        lib.showBooks();
    }
}

