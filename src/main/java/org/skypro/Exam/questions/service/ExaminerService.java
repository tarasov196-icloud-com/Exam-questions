package org.skypro.Exam.questions.service;

import java.util.List;

public interface ExaminerService {
    List<Question> getQuestions(int amount);

}