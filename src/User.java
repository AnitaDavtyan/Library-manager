import java.util.ArrayList;

public class User implements Printable {
    private String username;

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    ArrayList<Book> booksUsername = new ArrayList<>();

    public void takeBook(Book book) {
        if (book.getStatusBook() == true) {
            booksUsername.add(book);
            book.issueBook();
        } else {
            System.out.println("Книга выдана другому пользователю");
        }
    }

    public void returnBook(Book book) {
        if (booksUsername.contains(book)) {
            booksUsername.remove(book);
            book.returnBook();
        } else {
            System.out.println("Книга отсутствует у пользователя");
        }
    }

    @Override
    public void printInfo() {
        System.out.println("Имя пользователя: " + username + ", Книги пользователя: " + booksUsername);
    }
}
