package com.xueshu.repository;

import com.xueshu.entity.Wanted;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WantedRepository extends JpaRepository<Wanted, Long> {
    
    List<Wanted> findByStatusOrderByCreatedAtDesc(Integer status);
    
    List<Wanted> findByCategoryAndStatusOrderByCreatedAtDesc(String category, Integer status);
    
    List<Wanted> findByMajorAndStatusOrderByCreatedAtDesc(String major, Integer status);
    
    List<Wanted> findByUserIdOrderByCreatedAtDesc(Long userId);
    
    @Query("SELECT w FROM Wanted w WHERE " +
           "(LOWER(w.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(w.author) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(w.isbn) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(w.category) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(w.major) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND w.status = 1 " +
           "ORDER BY w.createdAt DESC")
    List<Wanted> searchByKeyword(@Param("keyword") String keyword);
}
