package com.exam.portal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exam.portal.Entities.Question;
import com.exam.portal.Entities.Quiz;

public interface QuestionRepository extends JpaRepository<Question, Long>{
	 List<Question> findByQuiz(Quiz quiz);

}
