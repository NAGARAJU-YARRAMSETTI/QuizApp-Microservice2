package com.example.quiz_service.service;

import com.example.quiz_service.dao.QuizDao;
import com.example.quiz_service.dao.feign.QuizInterface;
import com.example.quiz_service.model.QuestionWrapper;
import com.example.quiz_service.model.Quiz;
import com.netflix.discovery.converters.Auto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;



import java.util.ArrayList;
import java.util.List;


@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;
    @Autowired
    QuizInterface quizInterface;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title)
    {
        List<Integer> questions = quizInterface.getQuestionsForQuiz(category,numQ).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionsIds(questions);
        quizDao.save(quiz);

//        List<Question> questions = questionDao.findRandomQuestionByCategory(category,numQ);
//        Quiz quiz = new Quiz();
//        quiz.setTitle(title);
//        quiz.setQuestions(questions);
//        quizDao.save(quiz);
        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(int id) {
      Quiz quiz = quizDao.findById(id).get();
      List<Integer> questionIds = quiz.getQuestionsIds();
      ResponseEntity<List<QuestionWrapper>> questions= quizInterface.getQuestionsById(questionIds);



       return questions;
    }

    public ResponseEntity<Integer> calculateresult(int id, List<com.example.quizzApp.model.Response> responses) {

//        Optional<Quiz> quiz = quizDao.findById(id);
//        List<com.example.quizzApp.model.Question> questions = quiz.get().getQuestions();
        int right=0;
//        int i=0;
//        for(com.example.quizzApp.model.Response response:responses)
//        {
//            if(response.getResponse().equals(questions.get(i)))
//                right++;
//            i++;
//
//        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}
