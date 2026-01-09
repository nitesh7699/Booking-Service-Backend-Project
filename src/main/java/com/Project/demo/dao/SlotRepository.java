package com.Project.demo.dao;

import com.Project.demo.Entities.SlotEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import jakarta.persistence.LockModeType;
import java.time.LocalDateTime;
import java.util.Optional;

public interface SlotRepository extends JpaRepository<SlotEntity, Long> {

    @Query("""
        SELECT COUNT(s) > 0 FROM Slot s
        WHERE s.venue.id = :venueId
          AND s.startTime < :endTime
          AND s.endTime > :startTime
    """)
    boolean existsOverlappingSlot(
            Long venueId,
            LocalDateTime startTime,
            LocalDateTime endTime
    );

    @Query("""
        SELECT COUNT(s) > 0 FROM Slot s
        WHERE s.venue.id = :venueId
          AND s.available = true
          AND s.startTime >= :start
          AND s.endTime <= :end
    """)
    boolean existsAvailableSlot(
            Long venueId,
            LocalDateTime start,
            LocalDateTime end
    );


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM Slot s WHERE s.id = :id")
    Optional<SlotEntity> findByIdForUpdate(Long id);
}
