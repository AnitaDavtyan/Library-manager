import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(String getName) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getName().equals(getName)) {
                books.remove(i);
                i--;
            }

        }
    }

    public User findUserByName(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    public Book findBookByName(String getName) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getName().equals(getName)) {
                return books.get(i);
            }
        }
        return null;
    }

    public ArrayList<Book> findBookByAuthor(String getAuthor) {
        ArrayList<Book> results = new ArrayList<>();
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getAuthor().equals(getAuthor)) {
                results.add(books.get(i));
            }
        }
        return results;
    }

    public void printAllBooks() {
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            book.printInfo();
        }
    }

    public void lendBook(String getName, String getUsername) {
        Book infoBook = findBookByName(getName);
        if (infoBook == null) {
            throw new RuntimeException("Книга не найдена");
        }
        User infoUsername = findUserByName(getUsername);
        if (infoUsername == null) {
            throw new RuntimeException("Пользователь не зарегистрирован");
        }
        if (infoBook.getStatusBook()) {
            infoUsername.takeBook(infoBook);
        } else {
            throw new RuntimeException("Книга уже занята");
        }
    }

    public void returnBook(String getName, String getUsername) {
        Book infoBook = findBookByName(getName);
        if (infoBook == null) {
            throw new RuntimeException("Книга не найдена");
        }
        User infoUsername = findUserByName(getUsername);
        if (infoUsername == null) {
            throw new RuntimeException("Пользователь не зарегистрирован");
        }
        infoUsername.returnBook(infoBook);
    }
}
