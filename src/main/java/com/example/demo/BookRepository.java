package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Spring Data JPA will automatically create the query for this method
     * based on its name. It will find all Book entities where the
     * 'title' field matches the given string.
     */
    List<Book> findByTitle(String title);
}