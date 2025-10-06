package com.quizapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.quizapp.dto.QuestionsDto;
import com.quizapp.model.Quiz;
import com.quizapp.service.QuizService;

@RestController
@RequestMapping("/quiz")
public class QuizController {

	@Autowired
	private QuizService quizService;

	@PostMapping("/create")
	public ResponseEntity<String> createQuiz(@RequestParam String title, @RequestParam String category,
			@RequestParam int numQ) {
		return quizService.createQuiz(title, category, numQ);
	}

	@GetMapping("/getById/{id}")
	public List<QuestionsDto> getAllQuiz(@PathVariable Integer id) {
		return quizService.getAllQuiz(id);
	}
}