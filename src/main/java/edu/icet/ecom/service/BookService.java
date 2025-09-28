package edu.icet.ecom.service;

import edu.icet.ecom.model.Book;
import edu.icet.ecom.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    BookRepository bookRepository;

    public void geAllDetails(){
        bookRepository.findAll();
    }

    public void add(){
        Book book = new Book(
                1L,
                "Madol Duwa",
                "Martin Wickramasinghe",
                "Sarasavi",
                "978-955-31-0525-7",
                "Sinhala Literature",
                12
        );
        System.out.println("add method");
        bookRepository.save(book);
    }
}
