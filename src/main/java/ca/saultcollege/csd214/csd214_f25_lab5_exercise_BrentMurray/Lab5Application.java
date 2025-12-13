package ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray;

import ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.entities.*;
import ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.repositories.*;
import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class Lab5Application implements CommandLineRunner {
	private final BookEntityRepository bookRepository;
	private final MagazineEntityRepository magazineRepository;
	private final DiscMagEntityRepository discMagRepository;
	private final TicketEntityRepository ticketRepository;

	public Lab5Application(BookEntityRepository bookRepository,
						   MagazineEntityRepository magazineRepository,
						   DiscMagEntityRepository discMagRepository,
						   TicketEntityRepository ticketRepository) {
		this.bookRepository = bookRepository;
		this.magazineRepository = magazineRepository;
		this.discMagRepository = discMagRepository;
		this.ticketRepository = ticketRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(Lab5Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Faker faker = new Faker();

		System.out.println("Seeding the database...");

		System.out.println("Creating Books...");
		for (int i = 0; i < 10; i++) {
			BookEntity book = new BookEntity();
			book.setTitle(faker.book().title());
			book.setAuthor(faker.book().author());
			book.setPrice(Double.parseDouble(faker.commerce().price(10, 100)));
			book.setCopies(faker.number().numberBetween(1, 50));
			book.setIsbn10(faker.code().isbn10());
			book.setDescription(faker.lorem().sentence(10));
			book.setName(book.getTitle());
			bookRepository.save(book);
			System.out.println("   ✓ " + book.getTitle() + " by " + book.getAuthor());
		}

		String[] famousAuthors = {"Julius Caesar", "William Shakespeare", "Jane Austen"};
		for (String author : famousAuthors) {
			BookEntity book = new BookEntity();
			book.setTitle(faker.book().title());
			book.setAuthor(author);
			book.setPrice(Double.parseDouble(faker.commerce().price(15, 80)));
			book.setCopies(faker.number().numberBetween(5, 30));
			book.setIsbn10(faker.code().isbn10());
			book.setDescription(faker.lorem().sentence(12));
			book.setName(book.getTitle());
			bookRepository.save(book);
			System.out.println(book.getTitle() + " by " + author);
		}

		System.out.println("\nCreating Magazines...");
		String[] magazineNames = {"Tech Weekly", "Fashion Today", "Sports Illustrated",
				"National Geographic", "Time Magazine", "Scientific American"};
		for (String magName : magazineNames) {
			MagazineEntity magazine = new MagazineEntity();
			magazine.setTitle(magName);
			magazine.setPrice(Double.parseDouble(faker.commerce().price(5, 25)));
			magazine.setCopies(faker.number().numberBetween(10, 100));
			magazine.setIsbn10(faker.code().isbn10());
			magazine.setDescription(faker.lorem().sentence(8));
			magazine.setOrderQty(faker.number().numberBetween(20, 200));
			magazine.setCurrentIssue(faker.date().past(30, TimeUnit.DAYS));
			magazineRepository.save(magazine);
			System.out.println(magazine.getTitle());
		}

		System.out.println("\nCreating DiscMags...");
		String[] discMagNames = {"PC Gamer with Disc", "Computer Arts with CD",
				"Linux Format with DVD", "Maximum PC with Disc"};
		for (String discMagName : discMagNames) {
			DiscMagEntity discMag = new DiscMagEntity();
			discMag.setTitle(discMagName);
			discMag.setPrice(Double.parseDouble(faker.commerce().price(10, 35)));
			discMag.setCopies(faker.number().numberBetween(5, 50));
			discMag.setIsbn10(faker.code().isbn10());
			discMag.setDescription(faker.lorem().sentence(10));
			discMag.setOrderQty(faker.number().numberBetween(15, 150));
			discMag.setCurrentIssue(faker.date().past(15, TimeUnit.DAYS));
			discMag.setHasDisc(true);
			discMagRepository.save(discMag);
			System.out.println(discMag.getTitle());
		}

		System.out.println("\nCreating Event Tickets...");
		String[] eventDescriptions = {
				"Concert: Rondodasosa Live at San Siro",
				"Theatre: Othello",
				"Sports: Coppa Italia Final",
				"Comedy: Stand-up Night with Sebastian Maniscalco",
				"Movie: Goodfellas",
		};
		for (String eventDesc : eventDescriptions) {
			TicketEntity ticket = new TicketEntity();
			ticket.setDescription(eventDesc);
			ticket.setPrice(Double.parseDouble(faker.commerce().price(25, 200)));
			ticketRepository.save(ticket);
			System.out.println(ticket.getDescription());
		}

		System.out.println("Summary");
		System.out.println("Books: " + bookRepository.count());
		System.out.println("Magazines: " + magazineRepository.count());
		System.out.println("Disc Magazines: " + discMagRepository.count());
		System.out.println("Tickets: " + ticketRepository.count());

		System.out.println("Application is ready");
		System.out.println("Visit: http://localhost:6767/");
	}
}