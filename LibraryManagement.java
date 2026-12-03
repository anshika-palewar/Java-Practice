package assignment07;
import java.util.*;
import java.util.ArrayList;

public class LibraryManagement {
	public static void main(String []args) {
		Scanner s= new Scanner(System.in);
		ArrayList<Book> l= new ArrayList();
		
		l.add(new Book(101, "Maths" ,500, "RD Sharma"));
		l.add(new Book(102, "History" ,550, "Tiwari"));
		l.add(new Book(103, "Java" ,400, "Louis"));
		l.add(new Book(104, "C" ,300, "Stephen"));
		l.add(new Book(105, "Python" ,350, "Gupta"));
		System.out.println("Display all Book Record");
		
		l.stream().forEach(b-> System.out.println(b));
		System.out.println("\n-----------------");
		System.out.println(" Books whose price are above 400: ");
		
	    l.stream().filter(b->b.price>=400).forEach(b->System.out.println(b));
		}

}
