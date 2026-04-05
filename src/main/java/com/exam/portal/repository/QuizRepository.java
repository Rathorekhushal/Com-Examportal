package com.exam.portal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exam.portal.Entities.Category;
import com.exam.portal.Entities.Quiz;

@Repository
public interface QuizRepository  extends JpaRepository<Quiz, Long>{
	 List<Quiz> findByCategory(Category category);
	    List<Quiz> findByActiveTrue();

}
