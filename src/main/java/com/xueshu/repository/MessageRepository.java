package com.xueshu.repository;

import com.xueshu.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    @Query("SELECT m FROM Message m WHERE (m.fromUserId = :userId AND m.toUserId = :otherId) OR (m.fromUserId = :otherId AND m.toUserId = :userId) ORDER BY m.createdAt ASC")
    List<Message> findConversation(@Param("userId") Long userId, @Param("otherId") Long otherId);

    @Query("SELECT DISTINCT CASE WHEN m.fromUserId = :userId THEN m.toUserId ELSE m.fromUserId END as userId FROM Message m WHERE (m.fromUserId = :userId OR m.toUserId = :userId) AND m.isDeleted = 0 GROUP BY userId ORDER BY MAX(m.createdAt) DESC")
    List<Long> findConversationUsers(@Param("userId") Long userId);

    long countByToUserIdAndIsReadAndIsDeleted(Long toUserId, Integer isRead, Integer isDeleted);

    @Modifying
    @Query("UPDATE Message m SET m.isRead = :isRead WHERE m.toUserId = :toUserId AND m.fromUserId = :fromUserId")
    void updateByToUserIdAndFromUserIdAndIsRead(@Param("toUserId") Long toUserId, @Param("fromUserId") Long fromUserId, @Param("isRead") Integer isRead);
}