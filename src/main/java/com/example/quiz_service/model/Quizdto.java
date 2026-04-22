package com.example.quiz_service.model;

import lombok.Data;

@Data
public class Quizdto {
    String categoryName;
    Integer numQuestions;
    String title;
}
