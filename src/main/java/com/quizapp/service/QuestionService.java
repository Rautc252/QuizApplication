package com.quizapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.quizapp.model.Question;
import com.quizapp.model.Quiz;
import com.quizapp.model.Response;
import com.quizapp.repository.QuestionRepository;
import com.quizapp.repository.QuizRepository;

@Service
public class QuestionService {

	@Autowired
	QuestionRepository questionRepo;

	@Autowired
	QuizRepository quizRepository;

	public List<Question> getAllQuestions() {

		return questionRepo.findAll();
	}

	public List<Question> getQuestionsByCategory(String category) {

		return questionRepo.findByCategory(category);
	}

	public String addQuestion(Question question) {

		questionRepo.save(question);
		return "Success";
	}

	public List<Question> getQuestionsByCategoryAndnumQ(String title, String category, int numQ) {

		List<Question> all = questionRepo.getQuestionsByCategory(category);
		return all.stream().limit(numQ).toList();

	}

	public ResponseEntity<Integer> getScore(Integer id, List<Response> responses) {

		Quiz quiz = quizRepository.findById(id).get();
		List<Question> questions = quiz.getQuestions();
		int right = 0;
		int i = 0;
		for (Response response : responses) {
			Question question = questionRepo.findById(response.getId()).get();
			if (response.getResponse().equals(question.getRightAnswer()))
				right++;
			
			i++;
		}
		return new ResponseEntity<>(right, HttpStatus.OK);
	}

}
