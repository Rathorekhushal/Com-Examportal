package com.exam.portal.service;

import com.exam.portal.Entities.Question;
import com.exam.portal.Entities.Quiz;
import com.exam.portal.repository.QuestionRepository;
import com.exam.portal.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuestionRepository questionRepository;

    // Create quiz
    public Quiz addQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    // Update quiz
    public Quiz updateQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    // Get all quizzes
    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    // Get only active quizzes (for users)
    public List<Quiz> getActiveQuizzes() {
        return quizRepository.findByActiveTrue();
    }

    // Get quiz by ID
    public Quiz getQuizById(Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found!"));
    }

    // Delete quiz
    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }

    // Get questions for a quiz (hide correct answer for user)
    public List<Question> getQuestionsForQuiz(Long quizId) {
        Quiz quiz = getQuizById(quizId);
        List<Question> questions = questionRepository.findByQuiz(quiz);

        // Shuffle and limit to numberOfQuestions
        Collections.shuffle(questions);
        int limit = quiz.getNumberOfQuestions();
        if (limit > 0 && questions.size() > limit) {
            questions = questions.subList(0, limit);
        }

        // Hide answer before sending to user
        questions.forEach(q -> q.setAnswer(null));
        return questions;
    }

    // Evaluate submitted quiz
    public Map<String, Object> evaluateQuiz(Long quizId,
                                             List<Question> submitted) {
        Quiz quiz = getQuizById(quizId);
        List<Question> correct = questionRepository.findByQuiz(quiz);

        // Map questionId → correct answer
        Map<Long, String> answerKey = correct.stream()
                .collect(Collectors.toMap(
                    Question::getQuesId,
                    Question::getAnswer));

        int correctCount = 0;
        int total = submitted.size();

        for (Question q : submitted) {
            String correctAns = answerKey.get(q.getQuesId());
            if (correctAns != null &&
                    correctAns.equalsIgnoreCase(q.getAnswer())) {
                correctCount++;
            }
        }

        double percentage = total > 0
                ? ((double) correctCount / total) * 100 : 0;

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("totalQuestions", total);
        result.put("correctAnswers", correctCount);
        result.put("wrongAnswers", total - correctCount);
        result.put("percentage", String.format("%.2f", percentage));
        result.put("status", percentage >= 50 ? "PASS" : "FAIL");
        return result;
    }
}