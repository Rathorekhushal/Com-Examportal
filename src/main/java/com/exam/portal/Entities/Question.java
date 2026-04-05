package com.exam.portal.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Question {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long quesId;
	private String content;
	private String option1;
	private String option2;
	private String option3;
	private String option4;
	private String answer;
	@ManyToOne
	private Quiz quiz;

}
