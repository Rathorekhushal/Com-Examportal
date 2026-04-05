package com.exam.portal.controller;

import com.exam.portal.Entities.Question;
import com.exam.portal.Entities.Quiz;
import com.exam.portal.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class QuizController {

    @Autowired
    private QuizService quizService;

    // ── Admin endpoints ──────────────────────────────

    // POST /api/admin/quiz
    @PostMapping("/api/admin/quiz")
    public ResponseEntity<Quiz> addQuiz(@RequestBody Quiz quiz) {
        return ResponseEntity.ok(quizService.addQuiz(quiz));
    }

    // PUT /api/admin/quiz/{id}
    @PutMapping("/api/admin/quiz/{id}")
    public ResponseEntity<Quiz> updateQuiz(
            @PathVariable Long id,
            @RequestBody Quiz quiz) {
        quiz.setQid(id);
        return ResponseEntity.ok(quizService.updateQuiz(quiz));
    }

    // DELETE /api/admin/quiz/{id}
    @DeleteMapping("/api/admin/quiz/{id}")
    public ResponseEntity<?> deleteQuiz(@PathVariable Long id) {
        quizService.deleteQuiz(id);
        return ResponseEntity.ok("Quiz deleted!");
    }

    // GET /api/admin/quizzes  (all quizzes)
    @GetMapping("/api/admin/quizzes")
    public ResponseEntity<List<Quiz>> getAllQuizzes() {
        return ResponseEntity.ok(quizService.getAllQuizzes());
    }

    // ── User endpoints ───────────────────────────────

    // GET /api/user/quizzes  (only active)
    @GetMapping("/api/user/quizzes")
    public ResponseEntity<List<Quiz>> getActiveQuizzes() {
        return ResponseEntity.ok(quizService.getActiveQuizzes());
    }

    // GET /api/user/quiz/{id}/questions  (start exam)
    @GetMapping("/api/user/quiz/{id}/questions")
    public ResponseEntity<List<Question>> startQuiz(
            @PathVariable Long id) {
        return ResponseEntity.ok(
            quizService.getQuestionsForQuiz(id));
    }

    // POST /api/user/quiz/{id}/submit  (submit exam)
    @PostMapping("/api/user/quiz/{id}/submit")
    public ResponseEntity<Map<String, Object>> submitQuiz(
            @PathVariable Long id,
            @RequestBody List<Question> answers) {
        return ResponseEntity.ok(
            quizService.evaluateQuiz(id, answers));
    }
}