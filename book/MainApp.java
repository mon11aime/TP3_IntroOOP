package book;

public class MainApp {

public static void main(String[] args) {

// A. Create book1 via the PARAMETERIZED constructor
Book book1 = new Book("Clean Code", "Robert C. Martin", 3200.0, 2008,464);

// B. Create book2 via the DEFAULT constructor + setters
Book book2 = new Book();
book2.setTitle("Effective Java");
book2.setAuthor("Joshua Bloch");
book2.setPrice(4500.0);
book2.setYear(2018);
//task1
book2.setPages(416);
// C. Display both
System.out.println("--- Book 1 ---");
book1.displayInfo();
System.out.println("--- Book 2 ---");
book2.displayInfo();

// D. Test VALIDATION -- these should be REJECTED
System.out.println("\n--- Testing validation ---");
book1.setPrice(-500.0); // Invalid price
book1.setYear(1200); // Invalid year
book1.setTitle(""); // Invalid title
book1.setAuthor(null); // Invalid author

// E. Valid changes should be accepted
book1.setPrice(2900.0); // Accepted
System.out.println("\n--- Book 1 after valid price update ---");
book1.displayInfo();

// F. isRecent() behavior
System.out.println("Is Book 1 recent? " + book1.isRecent());
System.out.println("Is Book 2 recent? " + book2.isRecent());

// G. Copy constructor
Book book3 = new Book(book1);
book3.setTitle("Clean Code (2nd Edition)");
System.out.println("\n--- Book 3 (copy of Book 1) ---");
book3.displayInfo();

// H. Static counter
System.out.println("Total books created: " + Book.getBookCount());
System.out.println("=== Book 1 ===");
book1.displayInfo();

System.out.println("=== Book 2 ===");
book2.displayInfo();

//task2

//task2

Book book4 = new Book("My Book", "My Author", 2000.0, 2020, 150);

System.out.println("=== Book 4 ===");
book4.displayInfo();

//task3

System.out.println("\n--- Testing invalid pages: 0 ---");
book4.setPages(0);
book4.displayInfo();

System.out.println("\n--- Testing invalid pages: -10 ---");
book4.setPages(-10);
book4.displayInfo();

System.out.println("\n--- Testing invalid year: 2050 ---");
book4.setYear(2050);
book4.displayInfo();

System.out.println("\n--- Testing valid pages: 300 ---");
book4.setPages(300);
book4.displayInfo();

System.out.println("\n--- Testing valid year: 2020 ---");
book4.setYear(2020);
book4.displayInfo();
//Task 4
System.out.println("Book 1 is long? " + book1.isLongBook());
System.out.println("Book 2 is long? " + book2.isLongBook());
System.out.println("Book 3 is long? " + book3.isLongBook());
System.out.println("Book 4 is long? " + book4.isLongBook());

// Task 5

Book book5 = new Book("My Book", "My Author");
System.out.println("=== Book 5 ===");
book5.displayInfo();
}
}
