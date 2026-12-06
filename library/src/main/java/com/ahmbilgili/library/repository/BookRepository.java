package com.ahmbilgili.library.repository;
import com.ahmbilgili.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

// A repository for Book, whose ID is of type "Long"
public interface BookRepository extends JpaRepository<Book, Long>{
    boolean existsByAuthorId(Long ID);
}
