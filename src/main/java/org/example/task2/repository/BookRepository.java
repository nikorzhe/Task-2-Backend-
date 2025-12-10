package org.example.task2.repository;

import jakarta.persistence.Id;
import org.example.task2.entity.Author;
import org.example.task2.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {
    Page<Book> findByGenreContainingIgnoreCaseAndAuthorIdAndYearPublished(String genre, Integer authorId, Integer yearPublished , Pageable pageable);
}
