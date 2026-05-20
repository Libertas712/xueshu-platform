package com.xueshu.repository;

import com.xueshu.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByStatusOrderByCreatedAtDesc(Integer status);
    List<Book> findByCategoryAndStatus(String category, Integer status);
}
