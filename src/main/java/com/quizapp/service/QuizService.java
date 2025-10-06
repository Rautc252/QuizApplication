package com.quizapp.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.quizapp.dto.QuestionsDto;
import com.quizapp.model.Question;
import com.quizapp.model.Quiz;
import com.quizapp.repository.QuizRepository;

@Service
public class QuizService {

	@Autowired
	QuestionService questionService;

	@Autowired
	QuizRepository quizRepo;

	public ResponseEntity<String> createQuiz(String title, String category, int numQ) {

		Quiz quiz = new Quiz();

		List<Question> questions = questionService.getQuestionsByCategoryAndnumQ(title, category, numQ);

		quiz.setTitle(title);
		quiz.setQuestions(questions);

		quizRepo.save(quiz);
		return new ResponseEntity<>("Success", HttpStatus.CREATED);
	}

	public List<QuestionsDto> getAllQuiz(Integer id) {
		Optional<Quiz> list = quizRepo.findById(id);
		List<Question> questions = list.get().getQuestions();
		List<QuestionsDto> listforuser = convertToDao(questions);
		return listforuser;
	}

	public List<QuestionsDto> convertToDao(List<Question> questions) {
		return questions.stream().map(q -> new QuestionsDto(q.getId(), q.getQuestionTitle(), q.getOption1(),
				q.getOption2(), q.getOption3(), q.getOption4())).collect(Collectors.toList());
	}
}
