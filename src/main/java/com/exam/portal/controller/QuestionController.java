package com.exam.portal.controller;

import com.exam.portal.Entities.Question;
import com.exam.portal.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    // ── Admin endpoints ──────────────────────────────

    // POST /api/admin/question
    @PostMapping("/api/admin/question")
    public ResponseEntity<Question> addQuestion(
            @RequestBody Question question) {
        return ResponseEntity.ok(
            questionService.addQuestion(question));
    }

    // PUT /api/admin/question/{id}
    @PutMapping("/api/admin/question/{id}")
    public ResponseEntity<Question> updateQuestion(
            @PathVariable Long id,
            @RequestBody Question question) {
        question.setQuesId(id);
        return ResponseEntity.ok(
            questionService.updateQuestion(question));
    }

    // DELETE /api/admin/question/{id}
    @DeleteMapping("/api/admin/question/{id}")
    public ResponseEntity<?> deleteQuestion(
            @PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.ok("Question deleted!");
    }

    // GET /api/admin/quiz/{quizId}/questions  (all with answers)
    @GetMapping("/api/admin/quiz/{quizId}/questions")
    public ResponseEntity<List<Question>> getQuestionsByQuiz(
            @PathVariable Long quizId) {
        return ResponseEntity.ok(
            questionService.getQuestionsByQuiz(quizId));
    }
}