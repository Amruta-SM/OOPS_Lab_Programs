
class Book
{
    int BookID;
    String Title, Author;
    double Price;

    static int count = 0;

    Book(int id, String t, String a, double p)
    {
        BookID = id;
        Title = t;
        Author = a;
        Price = p;
        count++;
    }

    void display()
    {
        System.out.println("Book ID: " + BookID);
        System.out.println("Title: " + Title);
        System.out.println("Author: " + Author);
        System.out.println("Price: " + Price);
    }

    void search(int id)
    {
        if(BookID == id)
            display();
    }

    void search(String title)
    {
        if(Title.equalsIgnoreCase(title))
            display();
    }

    Book costlier(Book b)
    {
        if(Price > b.Price)
            return this;
        else
            return b;
    }

    static void totalBooks()
    {
        System.out.println("Total Books: " + count);
    }
}

class BookDemo
{
    public static void main(String args[])
    {
        Book b1 = new Book(101, "Java", "James", 500);
        Book b2 = new Book(102, "Python", "Guido", 600);
        Book b3 = new Book(103, "C Programming", "Dennis", 400);

        System.out.println("Book Details");

        b1.display();
        System.out.println();

        b2.display();
        System.out.println();

        b3.display();

        System.out.println("\nSearch by Book ID:");
        b1.search(101);

        System.out.println("\nSearch by Title:");
        b2.search("Python");

        System.out.println("\nCostlier Book:");
        Book b = b1.costlier(b2);
        b.display();

        System.out.println();
        Book.totalBooks();
    }
}
