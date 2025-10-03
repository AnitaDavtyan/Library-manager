public class Book implements Printable {
    private String name;
    private String author;
    private int yearBook;
    private boolean statusBook;

    public Book(String name, String author, int yearBook, boolean statusBook) {
        this.name = name;
        this.author = author;
        this.yearBook = yearBook;
        this.statusBook = true;
    }

    public void setName (String name) {
        this.name = name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setYearBook(int yearBook) {
        this.yearBook = yearBook;
    }

    public void setStatusBook(boolean statusBook) {
        this.statusBook = statusBook;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public int getYearBook() {
        return yearBook;
    }

    public boolean getStatusBook() {
        return statusBook;
    }

    @Override
    public void printInfo() {
        System.out.println("Название: " + name + ", Автор: " + author + ", Год: " + yearBook + ", Статус: " + statusBook + ".");
    }

    @Override
    public String toString() {
        return name + " (" + author + ", " + yearBook + ")";
    }

    public void issueBook() {
        if (!statusBook) {
            System.out.println("Книгу выдать нельзя");
        } else {
            statusBook = false;
            System.out.println("Выдана");
        }
    }

    public void returnBook() {
        if (!statusBook) {
            statusBook = true;
            System.out.println("Книга возвращена");
        } else {
            System.out.println("Книгу нельзя вернуть, она и так свободна");
        }
    }
}

