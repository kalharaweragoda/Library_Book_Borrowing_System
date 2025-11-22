package edu.icet.ecom.controller;

import edu.icet.ecom.model.dto.BookDTO;
import edu.icet.ecom.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;
import java.util.List;

@RequestMapping("/Book")
@RestController
@CrossOrigin(origins = "http://localhost:5173/")
public class BookController {

    @Autowired
    BookService bookService;

    @PostMapping("/add")
    public void add(@RequestBody BookDTO book){
        bookService.add(book);
    }

    @GetMapping
    public String testUser(){
        return "booktest";
    }

    @PostMapping("/save")
    public void save(@RequestBody BookDTO bookDTO){
        System.out.println(bookDTO);
       // bookService.add(bookDTO);
    }

    @GetMapping("/all")
    public List<BookDTO> getAllDetails(){
        return bookService.getAllDetails();
    }

    @GetMapping("/search")
    public BookDTO searchById(String bookId){
        return bookService.searchById(bookId);
    }

    @GetMapping("get/{id}")
    public Book getById(@PathVariable String id){
        return bookService.getById(id);
    }

    @PutMapping("/update")
    public void update(@RequestBody BookDTO updatedBook){
        bookService.update(updatedBook);
    }

//    @GetMapping
//    public String getName(){
//        return "Madol Doowa";
//    }

    @DeleteMapping("/delete/{id}")
    public boolean deleteById(@PathVariable String id){
        return bookService.deleteById(id);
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
