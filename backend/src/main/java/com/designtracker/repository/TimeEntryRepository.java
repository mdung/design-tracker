package com.designtracker.repository;

import com.designtracker.model.TimeEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TimeEntryRepository extends JpaRepository<TimeEntry, Long> {
    List<TimeEntry> findByProjectId(Long projectId);
    List<TimeEntry> findByUserId(Long userId);
    List<TimeEntry> findByProjectIdAndUserId(Long projectId, Long userId);
    
    @Query("SELECT t FROM TimeEntry t WHERE t.date BETWEEN :startDate AND :endDate")
    List<TimeEntry> findByDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}

