package org.skypro.Exam.questions.serviceTest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.skypro.Exam.questions.service.ExaminerServiceImpl;
import org.skypro.Exam.questions.service.Question;
import org.skypro.Exam.questions.service.QuestionService;
import org.springframework.web.server.ResponseStatusException;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;


class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    private ExaminerServiceImpl examinerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        examinerService = new ExaminerServiceImpl(questionService);
    }


    @Test
    void getQuestions_ShouldReturnRequestedAmount_WhenEnoughQuestionsAvailable() {

        Question question = new Question("Q1", "A1");
        List<Question> questions = Collections.singletonList(question);


        when(questionService.getAllQuestions()).thenReturn(questions);
        when(questionService.getRandomQuestion()).thenReturn(question);

        int amount = 1;
        List<Question> result = examinerService.getQuestions(amount);

        assertNotNull(result);
        assertEquals(amount, result.size());
        assertTrue(questions.containsAll(result));
    }

    @Test
    void getQuestions_ShouldThrowException_WhenNoQuestionsAvailable() {
        when(questionService.getAllQuestions()).thenReturn(Collections.emptyList());

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> examinerService.getQuestions(1));

        assertEquals("Нет доступных вопросов", exception.getReason());
    }

    @Test
    void getQuestions_ShouldThrowException_WhenRequestedMoreThanAvailable() {
        List<Question> questions = Arrays.asList(
                new Question("Q1", "A1")
        );
        when(questionService.getAllQuestions()).thenReturn(questions);

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> examinerService.getQuestions(5));

        assertEquals("Запрошено больше вопросов, чем есть в базе", exception.getReason());
    }
}