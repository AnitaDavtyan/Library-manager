public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Book book1 = new Book("Мастер и Маргарита", "Булгаков", 1967, true);
        Book book2 = new Book("Война и мир", "Толстой", 1869, true);
        library.addBook(book1);
        library.addBook(book2);

        User user1 = new User();
        user1.setUsername("Анита");
        library.addUser(user1);

        library.lendBook("Мастер и Маргарита", "Анита");

        library.printAllBooks();
        user1.printInfo();

        library.returnBook("Мастер и Маргарита", "Анита");

        library.printAllBooks();
        user1.printInfo();
    }
}