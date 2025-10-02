public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Author author1 = new Author("Иван", "Иванов");
        Author author2 = new Author("Мария", "Петрова");

        Book book1 = new Book("Java для начинающих", author1, 2019);
        Book book2 = new Book("Современное программирование", author2, 2021);

        System.out.println("Книга: " + book1.getTitle() + ", Автор: " + book1.getAuthor().getFirstName() + " " + book1.getAuthor().getLastName() + ", Год: " + book1.getPublicationYear());
        System.out.println("Книга: " + book2.getTitle() + ", Автор: " + book2.getAuthor().getFirstName() + " " + book2.getAuthor().getLastName() + ", Год: " + book2.getPublicationYear());
        book1.setPublicationYear(2023);

        System.out.println("После обновления года публикации:");
        System.out.println("Книга: " + book1.getTitle() + ", Автор: " + book1.getAuthor().getFirstName() + " " + book1.getAuthor().getLastName() + ", Год: " + book1.getPublicationYear());
    }
}
