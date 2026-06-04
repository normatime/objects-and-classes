public class Book {

    private String bookTitle;
    private Author author;
    private int yearPublication;

    public Book(String bookTitle, int yearPublication, Author author) {
        this.bookTitle = bookTitle;
        this.author = author;
        this.yearPublication = yearPublication;

    }

    public String getBookTitle(){
        return this.bookTitle;
    }
    public int getYearPublication(){
        return this.yearPublication;
    }
    public Author getAuthor(){
        return this.author;
    }
    public void setYearPublication(int yearPublication){
        this.yearPublication = yearPublication;
    }


}
