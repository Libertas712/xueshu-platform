package com.xueshu.repository;

import com.xueshu.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByStatusOrderByCreatedAtDesc(Integer status);
    List<Book> findByCategoryAndStatus(String category, Integer status);
    List<Book> findByCategoryAndStatusOrderByCreatedAtDesc(String category, Integer status);
    List<Book> findByMajorAndStatusOrderByCreatedAtDesc(String major, Integer status);
    
    @Query("SELECT b FROM Book b WHERE " +
           "(LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(b.author) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(b.isbn) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(b.category) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(b.major) LIKE LOWER(CONCAT('%', :keyword, '%')))" +
           "AND b.status = 1 " +
           "ORDER BY b.createdAt DESC")
    List<Book> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT b FROM Book b WHERE " +
           "(LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(b.author) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(b.isbn) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(b.category) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(b.major) LIKE LOWER(CONCAT('%', :keyword, '%')))" +
           "AND b.status = 1 " +
           "AND b.sellerId <> :excludeUserId " +
           "ORDER BY b.createdAt DESC")
    List<Book> searchByKeywordExcludeUser(@Param("keyword") String keyword, @Param("excludeUserId") Long excludeUserId);

    @Query("SELECT b FROM Book b WHERE b.status = 1 AND b.sellerId <> :excludeUserId ORDER BY b.createdAt DESC")
    List<Book> findByStatusExcludeUserOrderByCreatedAtDesc(@Param("excludeUserId") Long excludeUserId);
    List<Book> findBySellerIdOrderByCreatedAtDesc(Long sellerId);
}
