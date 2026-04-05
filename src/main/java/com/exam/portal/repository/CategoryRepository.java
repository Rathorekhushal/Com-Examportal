package com.exam.portal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exam.portal.Entities.Category;

@Repository
public interface CategoryRepository  extends JpaRepository<Category, Long>{
	 // JpaRepository gives: save, findById, findAll, deleteById

}
