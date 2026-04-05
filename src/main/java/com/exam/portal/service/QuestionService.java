package com.exam.portal.service;

import com.exam.portal.Entities.Question;
import com.exam.portal.Entities.Quiz;
import com.exam.portal.repository.QuestionRepository;
import com.exam.portal.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private QuizRepository quizRepository;

    // Add question to a quiz
    public Question addQuestion(Question question) {
        return questionRepository.save(question);
    }

    // Update question
    public Question updateQuestion(Question question) {
        return questionRepository.save(question);
    }

    // Get all questions
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    // Get questions by quiz
    public List<Question> getQuestionsByQuiz(Long quizId) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found!"));
        return questionRepository.findByQuiz(quiz);
    }

    // Get question by ID
    public Question getQuestionById(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Question not found!"));
    }

    // Delete question
    public void deleteQuestion(Long id) {
        questionRepository.deleteById(id);
    }
}