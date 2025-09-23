package com.example.Quiz.App.repository;

import com.example.Quiz.App.model.Question;
import com.example.Quiz.App.model.QuestionDTO;
import org.hibernate.type.descriptor.jdbc.TinyIntAsSmallIntJdbcType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {

    @Query(value = "SELECT * FROM question ORDER BY RAND() LIMIT 5",nativeQuery = true)
    List<Question> getFiveQuestions();
}
