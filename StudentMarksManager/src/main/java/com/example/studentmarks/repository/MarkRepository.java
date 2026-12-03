package com.example.studentmarks.repository;

import com.example.studentmarks.entity.StudentMark;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MarkRepository extends JpaRepository<StudentMark, Integer> {

    List<StudentMark> findByMarksGreaterThanEqual(Integer minMarks);

    List<StudentMark> findBySubjectIgnoreCase(String subject);

    // Explicit @Query so the Pageable (page 0, size = N) alone decides how many rows are returned.
    @Query("SELECT s FROM StudentMark s ORDER BY s.marks DESC")
    List<StudentMark> findTopNByOrderByMarksDesc(Pageable pageable);
}
