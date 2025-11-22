package edu.icet.ecom.service;

import edu.icet.ecom.model.entity.BookEntity;
import edu.icet.ecom.model.dto.BookDTO;
import edu.icet.ecom.repository.BookRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    BookRepository bookRepository;

    private ModelMapper mapper = new ModelMapper();

    public void geAllDetails(){
        bookRepository.findAll();
    }

    public void add(BookDTO bookDTO){
//        BookEntity bookEntity = (new BookEntity(
//                book.getId(),
//                book.getTitle(),
//                book.getAuthor(),
//                book.getPublisher(),
//                book.getIsbn(),
//                book.getCategory(),
//                book.getAvailableCopies()
//        ));
        BookEntity bookEntity = mapper.map(bookDTO, BookEntity.class);
        bookRepository.save(bookEntity);
    }


    public List<BookDTO> getAllDetails(){
        List<BookEntity> all = bookRepository.findAll();
        List<BookDTO>bookList = new ArrayList<>();

        for (BookEntity bookEntity : all){
            bookList.add(new BookDTO(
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

    public long getId(){
        return 1;
    }

    public BookDTO searchById(String bookId){
        Optional<BookEntity> byId = bookRepository.findById(Long.parseLong(bookId));
        BookEntity bookEntity = byId.get();
//        return  new BookDTO(
//                bookEntity.getId(),
//                bookEntity.getTitle(),
//                bookEntity.getAuthor(),
//                bookEntity.getPublisher(),
//                bookEntity.getIsbn(),
//                bookEntity.getCategory(),
//                bookEntity.getAvailableCopies()
//        );

        return mapper.map(bookEntity,BookDTO.class);
    }

    public void update(BookDTO updatedBook){
//        bookRepository.save(new BookEntity(
//                updatedBook.getId(),
//                updatedBook.getTitle(),
//                updatedBook.getAuthor(),
//                updatedBook.getPublisher(),
//                updatedBook.getIsbn(),
//                updatedBook.getCategory(),
//                updatedBook.getAvailableCopies()
//        ));
        BookEntity bookEntity = mapper.map(updatedBook, BookEntity.class);
    }

    public Book getById(String id) {
        return null;
    }


    public boolean deleteById(String id) {

        return false;
    }
}
