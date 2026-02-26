package com.myteam.myapp.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "question_choices")
@Getter
@Setter
public class QuestionChoice {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "choice_id")
	private Integer id;

	@Column(name = "label", nullable = false)
	private String Label;

	@Column(name = "score", nullable = false)
	private Integer Score;

	@Column(name = "sort_order", nullable = false)
	private Integer sortOrder;

	@Column(name = "deleted_flg", nullable = false)
	private boolean deletedFlg = false;

	@ManyToOne
	@JoinColumn(name = "question_id")
	@JsonBackReference
	private Question question;

}