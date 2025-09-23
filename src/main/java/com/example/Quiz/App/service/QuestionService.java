package com.example.Quiz.App.service;

import com.example.Quiz.App.model.Question;
import com.example.Quiz.App.model.User;
import com.example.Quiz.App.repository.QuestionRepository;
import com.example.Quiz.App.repository.UserRepository;
import jakarta.persistence.AttributeOverride;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.AuthProvider;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepository questionRepository;

    @Autowired
    UserRepository userRepository;

    public void saveQuestion(List<Question> question){
        questionRepository.saveAll(question);
    }




}
