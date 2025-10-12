package edu.icet.ecom.service;

import edu.icet.ecom.model.entity.BookEntity;
import edu.icet.ecom.model.dto.Book;
import edu.icet.ecom.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    @Autowired
    BookRepository bookRepository;

    public void geAllDetails(){
        bookRepository.findAll();
    }

    public void add(Book book){
        BookEntity bookEntity = (new BookEntity(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPublisher(),
                book.getIsbn(),
                book.getCategory(),
                book.getAvailableCopies()
        ));
        System.out.println(bookEntity);
        bookRepository.save(bookEntity);
    }


    public List<Book> getAll(){
        List<BookEntity> all = bookRepository.findAll();

        List<Book>bookList = new ArrayList<>();

        for (BookEntity bookEntity : all){
            bookList.add(new Book(
                    bookEntity.getId(),
                    bookEntity.getTitle(),
                    bookEntity.getAuthor(),
                    bookEntity.getPublisher(),
                    bookEntity.getIsbn(),
                    bookEntity.getCategory(),
                    bookEntity.getAvailableCopies()
                    ));
        }
        return bookList;
    }
}
