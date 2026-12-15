class Book {
int id;
String title;
String author;
double prize;
static int count = 0;

Book (int id, String title, String author, double prize)
{
this.id = id;
this.title = title;
this.author=author;
this.prize=prize;
count++;
}

void display()
{
System.out.println("id" +id);
System.out.println("title" +title);
System.out.println("author" +author);
System.out.println("prize" +prize);
}

void search(int id)
{
if (id==id)
System.out.print("found" +title);
}

void search(String title)
{
if (title.equalsIgnoreCase(title))
System.out.print(" title found " +title);
}

Book costlier(Book b)
{
return prize>b.prize ?this:b;
}
}

public class Main {
public static void main(String[]args)
{
Book b1= new Book(101, "python" , "prena" , 2000);
Book b2 = new Book(102, "java", "sneha", 4000);
b1.display();
b2.display();

System.out.println(" book id");
b1.search(101);

System.out.println("title");
b2.search("java");

System.out.println(" costlier");
b1.costlier(b2).display();

System.out.println(" total books" +Book.count);
}
}
