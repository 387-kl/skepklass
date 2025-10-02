import java.util.Objects;
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Author author1 = new Author("Алексей", "Толстой");
        Author author2 = new Author("Анна", "Ахматова");

        Book book1 = new Book("Война и мир", author1, 1869);
        Book book2 = new Book("Реквием", author2, 1940);

        System.out.println(book1);
        System.out.println(book2);

        book1.setPublicationYear(1873);

        System.out.println("После изменения года публикации:");
        System.out.println(book1);
    }
}
