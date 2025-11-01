package com.example.demo.book;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public List<Book> findAll() { return repo.findAll(); }

    public Book findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Book not found: " + id));
    }

    public Book create(BookRequest req) {
        Book b = new Book(req.title(), req.author(), req.price());
        return repo.save(b);
    }

    public Book update(Long id, BookRequest req) {
        Book existing = findById(id);
        existing.setTitle(req.title());
        existing.setAuthor(req.author());
        existing.setPrice(req.price());
        return repo.save(existing);
    }

    public void delete(Long id) { repo.deleteById(id); }
}
