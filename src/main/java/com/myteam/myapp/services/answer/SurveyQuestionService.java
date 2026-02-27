package com.myteam.myapp.services.answer;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.Category;
import com.myteam.myapp.entity.Question;
import com.myteam.myapp.entity.QuestionChoice;
import com.myteam.myapp.repository.CategoryRepository;
import com.myteam.myapp.repository.QuestionChoiceRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SurveyQuestionService {

	private final CategoryRepository categoryRepository;
	private final QuestionChoiceRepository questionChoiceRepository;

	public List<Category> getSurveyStructure(Integer surveyId) {

		//  category + question
		List<Category> categories = categoryRepository.findCategoriesWithQuestions(surveyId);

		List<Integer> questionIds = categories.stream()
				.flatMap(c -> c.getQuestion().stream())
				.map(Question::getQuestionId)
				.toList();

		if (questionIds.isEmpty()) {
			return categories;
		}

		// choice
		List<QuestionChoice> questionChoice = questionChoiceRepository.findByQuestionIds(questionIds);

		// group choice
		Map<Integer, List<QuestionChoice>> choiceMap = questionChoice.stream()
				.collect(Collectors.groupingBy(
						(QuestionChoice ch) -> ch.getQuestion().getQuestionId()));

		// choices and question
		for (Category category : categories) {
			for (Question question : category.getQuestion()) {
				question.setQuestionChoice(
						choiceMap.getOrDefault(
								question.getQuestionId(),
								new ArrayList<>()));
			}
		}

		return categories;
	}
}