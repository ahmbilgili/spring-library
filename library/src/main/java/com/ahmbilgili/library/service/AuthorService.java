package com.ahmbilgili.library.service;
import com.ahmbilgili.library.dto.AuthorRequest;
import com.ahmbilgili.library.dto.AuthorResponse;
import com.ahmbilgili.library.entity.Author;
import com.ahmbilgili.library.entity.Book;
import com.ahmbilgili.library.exception.ResourceNotFoundException;
import com.ahmbilgili.library.repository.AuthorRepository;
import com.ahmbilgili.library.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@Transactional
public class AuthorService {
    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public AuthorService(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    public AuthorResponse create(AuthorRequest request) {
        Author author = new Author(request.name());
        return AuthorResponse.from(authorRepository.save(author));
    }

    @Transactional(readOnly = true)
    public List<AuthorResponse> getAll() {
        return authorRepository.findAll().stream()
                .map(AuthorResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public AuthorResponse getById(Long id) {
        return AuthorResponse.from(findAuthor(id));
    }

    public AuthorResponse update(Long id, AuthorRequest request) {
        Author author = findAuthor(id);
        author.setName(request.name());
        return AuthorResponse.from(author);
    }

    public void delete(Long id) {
        Author author = findAuthor(id);
        if (bookRepository.existsByAuthorId(id)) {
            throw new IllegalStateException("Cannot delete an author who still " +
                    "has books");
        }
        authorRepository.delete(author);
    }

    private Author findAuthor(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found: " + id));
    }
}
