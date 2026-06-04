import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Author author = new Author("Андрей", "Белый");
        Book book1 = new Book("Петербург", 1903, author);
        System.out.println("Название произведения - " + book1.getBookTitle());
        System.out.println("Год издания - " + book1.getYearPublication());

        String firstName = author.getFirstName();
        String lastName = author.getLastName();
        System.out.println("Автор произведения - "  + firstName + " " + lastName);

        System.out.println();
        System.out.println("-----------------------------------------");
        System.out.println();

        Author author2 = new Author("Михаил", "Лермонтов");
        Book book2 = new Book("Герой нашего времени", 1840, author);
        System.out.println("Название произведения - " + book2.getBookTitle());
        System.out.println("Год издания - " + book2.getYearPublication());
        String firstName2 = author2.getFirstName();
        String lastName2 = author2.getLastName();
        System.out.println("Автор произведения - " + firstName2 + " " + lastName2);
        book2.setYearPublication(1837);
        System.out.println("book2.getYearPublication() = " + book2.getYearPublication());

    }
}//