package com.example.Quiz.App.controller;

import com.example.Quiz.App.model.Question;
import com.example.Quiz.App.model.QuestionDTO;
import com.example.Quiz.App.model.User;
import com.example.Quiz.App.service.QuestionService;
import com.example.Quiz.App.service.UserService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;
import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @Autowired
    UserService userService;

    @PostMapping("saveQuestions")
    public void saveAll(@RequestBody List<Question> question){
        questionService.saveQuestion(question);
    }

    @PostMapping("quiz-start")
    public void quizStart(@RequestBody String userName){
        userService.quizStart(userName);
    }

    @GetMapping("next/{id}")
    public QuestionDTO getNextQuestion(@PathVariable int id){
        QuestionDTO question = userService.getNextQuestion(id);
        if(question==null){
            throw new RuntimeException("No more questions available for this quiz!");
        }
        return question;
    }

    @PostMapping("submit/{id}/{questionId}/{selectedAnswer}")
    public String submitAnswer(
            @PathVariable int id,
            @PathVariable int questionId,
            @PathVariable String selectedAnswer
    ){
        return userService.submitAnswer(id,questionId,selectedAnswer);
    }

    @GetMapping("result/{id}")
    public String finishQuiz(@PathVariable int id){
        return userService.result(id);
    }
}
