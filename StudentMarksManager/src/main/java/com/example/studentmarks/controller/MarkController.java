package com.example.studentmarks.controller;

import com.example.studentmarks.dto.StudentMarkDTO;
import com.example.studentmarks.service.MarkService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/marks")
public class MarkController {

    private final MarkService markService;

    public MarkController(MarkService markService) {
        this.markService = markService;
    }

    // MarkAdd
    @PostMapping
    public ResponseEntity<StudentMarkDTO> addMark(@RequestBody StudentMarkDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(markService.addMark(dto));
    }

    // MarkDisplay
    @GetMapping
    public ResponseEntity<List<StudentMarkDTO>> getAllMarks() {
        return ResponseEntity.ok(markService.getAllMarks());
    }

    // MarkGetById
    @GetMapping("/{studentId}")
    public ResponseEntity<StudentMarkDTO> getMarkById(@PathVariable Integer studentId) {
        return ResponseEntity.ok(markService.getMarkById(studentId));
    }

    // MarkUpdate
    @PutMapping("/{studentId}")
    public ResponseEntity<StudentMarkDTO> updateMark(@PathVariable Integer studentId,
                                                     @RequestBody StudentMarkDTO dto) {
        return ResponseEntity.ok(markService.updateMark(studentId, dto));
    }

    // MarkDelete
    @DeleteMapping("/{studentId}")
    public ResponseEntity<Void> deleteMark(@PathVariable Integer studentId) {
        markService.deleteMark(studentId);
        return ResponseEntity.noContent().build();
    }

    // Rep: Threshold
    @GetMapping("/reports/threshold")
    public ResponseEntity<List<StudentMarkDTO>> threshold(@RequestParam Integer minMarks) {
        return ResponseEntity.ok(markService.getMarksAboveThreshold(minMarks));
    }

    // Rep: Subject
    @GetMapping("/reports/subject")
    public ResponseEntity<List<StudentMarkDTO>> bySubject(@RequestParam String subject) {
        return ResponseEntity.ok(markService.getMarksBySubject(subject));
    }

    // Rep: TopScorers
    @GetMapping("/reports/top")
    public ResponseEntity<List<StudentMarkDTO>> topScorers(@RequestParam Integer limit) {
        return ResponseEntity.ok(markService.getTopScorers(limit));
    }
}
