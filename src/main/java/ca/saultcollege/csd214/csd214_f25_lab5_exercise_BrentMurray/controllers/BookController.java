package ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.controllers;

import ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.entities.BookEntity;
import ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.repositories.BookEntityRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookEntityRepository bookRepository;

    public BookController(BookEntityRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping
    public String listBooks(Model model) {
        List<BookEntity> books = bookRepository.findAll();
        model.addAttribute("books", books);
        return "bookList";
    }

    @GetMapping("/search")
    public String searchByAuthor(@RequestParam("author") String author, Model model) {
        List<BookEntity> books = bookRepository.findByAuthor(author);
        model.addAttribute("books", books);
        model.addAttribute("searchAuthor", author);
        return "bookList";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new BookEntity());
        return "bookForm";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        BookEntity book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book Id:" + id));
        model.addAttribute("book", book);
        return "bookForm";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute("book") BookEntity book) {
        if (book.getName() == null || book.getName().isEmpty()) {
            book.setName(book.getTitle());
        }
        bookRepository.save(book);
        return "redirect:/books";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable("id") Long id) {
        bookRepository.deleteById(id);
        return "redirect:/books";
    }
}