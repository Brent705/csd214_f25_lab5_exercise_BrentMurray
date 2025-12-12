package ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray;

import ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.entities.BookEntity;
import ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.repositories.BookEntityRepository;
import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.List;

@SpringBootApplication
public class Lab5Application implements CommandLineRunner {
	private final BookEntityRepository bookRepository;

	public Lab5Application(BookEntityRepository bookRepository) {
		this.bookRepository = bookRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(Lab5Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
// 1. Create an instance of the Faker class
		Faker faker = new Faker();

		// 2. Generate fake data for the Book entity
		// The Book class from the previous example has a constructor:
		// public Book(String name, double price, String author, String title)

		// Generate a book title and use it for the product name as well
		String bookTitle = faker.book().title();

		// Generate other book-related data
		String author = faker.book().author();
		int copies = (int) Math.random();
		String isbn10 = String.valueOf(Math.random());
		String description = "no description";
		double price = Double.parseDouble(faker.commerce().price(10, 100)); // Generate a price between 10.00 and 100.00

		// 3. Create a new Book instance with the generated data
		BookEntity randomBook = new BookEntity(bookTitle, price, copies, author, isbn10, description);

		// 4. Print the created Book object to the console
		System.out.println("--- Generated Book Entity ---");
		System.out.println(randomBook.toString());

		// --- You can also set the values using setters ---
		System.out.println("\n--- Another Example Using Setters ---");

		BookEntity anotherRandomBook = new BookEntity();
		anotherRandomBook.setTitle(faker.book().title());
		anotherRandomBook.setAuthor(faker.book().author());
		anotherRandomBook.setPrice(Double.parseDouble(faker.commerce().price(5, 50)));
		anotherRandomBook.setName(anotherRandomBook.getTitle()); // Often the name and title are the same for a book product

		BookEntity book1 = new BookEntity();
		book1.setTitle(faker.book().title());
		book1.setAuthor("Julius Caesar");
		book1.setPrice(Double.parseDouble(faker.commerce().price(5, 50)));
		book1.setName(book1.getTitle()); // Often the name and title are the same for a book product

		BookEntity book2 = new BookEntity();
		book2.setTitle(faker.book().title());
		book2.setAuthor("Julius Caesar");
		book2.setPrice(Double.parseDouble(faker.commerce().price(5, 50)));
		book2.setName(book2.getTitle()); // Often the name and title are the same for a book product



		System.out.println(anotherRandomBook.toString());
		bookRepository.save(randomBook);
		bookRepository.save(anotherRandomBook);
		bookRepository.save(book1);
		bookRepository.save(book2);

		List<BookEntity> allBooks = bookRepository.findAll();
		if (allBooks.isEmpty()) {
			System.out.println("No books found.");
			return;
		}

		System.out.println("--- Found Books ---");
		// Loop through the list and print each book's details
		for (BookEntity book : allBooks) {
			System.out.println("ID: " + book.getId() +
					", Title: " + book.getTitle() +
					", Author: " + book.getAuthor() +
					", Price: $" + String.format("%.2f", book.getPrice()));
		}

		System.out.println("--- Julius Caesars Books ---");
		List<BookEntity> caesarsBooks = bookRepository.findByAuthor("Julius Caesar");
		// Loop through the list and print each book's details
		for (BookEntity book : caesarsBooks) {
			System.out.println("ID: " + book.getId() +
					", Title: " + book.getTitle() +
					", Author: " + book.getAuthor() +
					", Price: $" + String.format("%.2f", book.getPrice()));
		}

		System.out.println("----------------------------------------");
	}
}
