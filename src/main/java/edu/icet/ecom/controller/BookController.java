package edu.icet.ecom.controller;

import edu.icet.ecom.model.dto.Book;
import edu.icet.ecom.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/Book")
@RestController
public class BookController {

    @Autowired
    BookService bookService;

    @PostMapping("/add")
    public void add(@RequestBody Book book){
        bookService.add(book);
    }

    @GetMapping("/all")
    public List<Book> getAll(){
        return bookService.getAll();
    }


    @GetMapping
    public String getName(){
        return "Madol Doowa";
    }

    @GetMapping("/{author}")
    public String getAuthor(@PathVariable String author){
        return author;
    }

    @GetMapping("/publisher/{publisher}")
    public String getPublisher(@PathVariable String publisher){
        return publisher;
    }
}
