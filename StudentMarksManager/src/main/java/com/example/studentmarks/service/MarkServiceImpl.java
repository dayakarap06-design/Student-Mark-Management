package com.example.studentmarks.service;

import com.example.studentmarks.dto.StudentMarkDTO;
import com.example.studentmarks.entity.StudentMark;
import com.example.studentmarks.exception.InvalidMarkException;
import com.example.studentmarks.exception.ResourceNotFoundException;
import com.example.studentmarks.repository.MarkRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MarkServiceImpl implements MarkService {

    private final MarkRepository markRepository;

    public MarkServiceImpl(MarkRepository markRepository) {
        this.markRepository = markRepository;
    }

    @Override
    public StudentMarkDTO addMark(StudentMarkDTO dto) {
        validate(dto);
        StudentMark entity = toEntity(dto);
        entity.setStudentId(null); // ID is AUTO_INCREMENT
        return toDto(markRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getAllMarks() {
        return toDtoList(markRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public StudentMarkDTO getMarkById(Integer studentId) {
        return toDto(findOrThrow(studentId));
    }

    @Override
    public StudentMarkDTO updateMark(Integer studentId, StudentMarkDTO dto) {
        validate(dto);
        StudentMark existing = findOrThrow(studentId);
        existing.setStudentName(dto.getStudentName().trim());
        existing.setSubject(dto.getSubject().trim());
        existing.setMarks(dto.getMarks());
        existing.setExamDate(dto.getExamDate());
        return toDto(markRepository.save(existing));
    }

    @Override
    public void deleteMark(Integer studentId) {
        StudentMark existing = findOrThrow(studentId);
        markRepository.delete(existing);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getMarksAboveThreshold(Integer minMarks) {
        if (minMarks == null || minMarks < 0 || minMarks > 100) {
            throw new InvalidMarkException("minMarks must be between 0 and 100");
        }
        return toDtoList(markRepository.findByMarksGreaterThanEqual(minMarks));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getMarksBySubject(String subject) {
        if (subject == null || subject.isBlank()) {
            throw new InvalidMarkException("Subject must not be blank");
        }
        return toDtoList(markRepository.findBySubjectIgnoreCase(subject.trim()));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getTopScorers(Integer limit) {
        if (limit == null || limit <= 0) {
            throw new InvalidMarkException("limit must be a positive number");
        }
        Pageable pageable = PageRequest.of(0, limit);
        return toDtoList(markRepository.findTopNByOrderByMarksDesc(pageable));
    }

    // ---------- helpers ----------

    private void validate(StudentMarkDTO dto) {
        if (dto == null) {
            throw new InvalidMarkException("Request body is required");
        }
        if (dto.getStudentName() == null || dto.getStudentName().isBlank()) {
            throw new InvalidMarkException("Student name must not be blank");
        }
        if (dto.getStudentName().trim().length() > 100) {
            throw new InvalidMarkException("Student name must be at most 100 characters");
        }
        if (dto.getSubject() == null || dto.getSubject().isBlank()) {
            throw new InvalidMarkException("Subject must not be blank");
        }
        if (dto.getSubject().trim().length() > 50) {
            throw new InvalidMarkException("Subject must be at most 50 characters");
        }
        if (dto.getMarks() == null || dto.getMarks() < 0 || dto.getMarks() > 100) {
            throw new InvalidMarkException("Marks must be between 0 and 100");
        }
        if (dto.getExamDate() == null) {
            throw new InvalidMarkException("Exam date is required (yyyy-MM-dd)");
        }
    }

    private StudentMark findOrThrow(Integer id) {
        return markRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student mark record not found with id: " + id));
    }

    private StudentMark toEntity(StudentMarkDTO dto) {
        return new StudentMark(dto.getStudentId(), dto.getStudentName().trim(), dto.getSubject().trim(),
                dto.getMarks(), dto.getExamDate());
    }

    private StudentMarkDTO toDto(StudentMark e) {
        return new StudentMarkDTO(e.getStudentId(), e.getStudentName(), e.getSubject(), e.getMarks(), e.getExamDate());
    }

    private List<StudentMarkDTO> toDtoList(List<StudentMark> list) {
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }
}
