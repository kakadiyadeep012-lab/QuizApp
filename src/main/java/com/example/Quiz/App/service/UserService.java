package com.example.Quiz.App.service;

import com.example.Quiz.App.model.Question;
import com.example.Quiz.App.model.QuestionDTO;
import com.example.Quiz.App.model.User;
import com.example.Quiz.App.repository.QuestionRepository;
import com.example.Quiz.App.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;


@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    QuestionRepository questionRepository;

    private Map<Integer, Queue<Question>> quizMap= new HashMap<>();

    public void quizStart(String userName){

        List<Question> questions = questionRepository.getFiveQuestions();
        User user=new User();
        user.setUserName(userName);
        userRepository.save(user);

        quizMap.put(user.getId(),new LinkedList<>(questions));

    }

    public QuestionDTO getNextQuestion(int id){
        Queue<Question> queue=quizMap.get(id);
        if(queue == null || queue.isEmpty()){
            return null;
        }

        Question question=queue.poll();
        return new QuestionDTO(question.getId(),question.getQuestion(),question.getOptionA(),question.getOptionB(),question.getOptionC(),question.getOptionD());
    }

    public String submitAnswer(int id,int question,String selectedAnswer){
        Queue<Question> queue=quizMap.get(id);
        if (queue == null || queue.isEmpty()) return "Your Quiz Is Completed";
        Question curr=queue.poll();
        if(curr.getId()!=question) return "Question Mismatched";
        User user=userRepository.findById(id)
                .orElseThrow(()->new RuntimeException("User not Found"));
        boolean correct = curr.getCorrectAnswer().equalsIgnoreCase(selectedAnswer);
        if(correct) {
            user.setCorrectAnswers(user.getCorrectAnswers()+1);
        }else {
            user.setWrongAnswers(user.getWrongAnswers()+1);
        }

        userRepository.save(user);
        return correct ? "✅ Correct!" : "❌ Wrong!";
    }

    public String result(int id){
        User user=userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return "User : " + user.getUserName() + "Correct Answers : " +  user.getCorrectAnswers() + " " +  "Wrong Answers : " + user.getWrongAnswers() ;
    }
}
