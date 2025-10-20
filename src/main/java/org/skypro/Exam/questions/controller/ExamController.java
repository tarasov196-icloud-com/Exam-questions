package org.skypro.Exam.questions.controller;

import org.skypro.Exam.questions.service.ExaminerService;
import org.skypro.Exam.questions.service.Question;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exam")
public class ExamController {

    private final ExaminerService examinerService;

    public ExamController(ExaminerService examinerService) {
        this.examinerService = examinerService;
    }


    @GetMapping("/questions")
    public ResponseEntity<List<Question>> getQuestions(@RequestParam int amount) {
        List<Question> questions = examinerService.getQuestions(amount);
        return ResponseEntity.ok(questions);
    }
}
