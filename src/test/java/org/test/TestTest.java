package org.test;

import org.junit.jupiter.api.Test;
import org.test.model.*;
import org.test.service.DefaultTestEvaluator;
import org.test.service.TestService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class TestTest {

    @Test
    public void takeTest(){
        User mike = new User("1", "Mike", "mike@gmail.com");
        Question q1 = new MCQuestion("1", "2 + 2 = ?", 5,
                List.of("1", "2", "3", "4"), 3);
        Question q2 = new MCQuestion("1", "6 / 3 = ?", 5,
                List.of("1", "2", "3", "4"), 1);
        Question q3 = new MCQuestion("1", "38 * 2 = ?", 5,
                List.of("76", "72", "78", "74"), 3);
        org.test.model.Test mathTest = new org.test.model.Test("1", "Math test", List.of(q1, q2, q3), 15);

        TestAttempt testAttempt = new TestAttempt("1", mike, mathTest);
        for (Question q : testAttempt.getTest().getQuestions()) {
            System.out.println(q.getText());
            if ((q instanceof MCQuestion)) {
                System.out.println(((MCQuestion) q).getOptions().toString());
            }
            testAttempt.submitAnswer(new MCQAnswer(q.getQuestionId(), 1));
        }
        TestService testService = new TestService(new DefaultTestEvaluator());
        TestResult testResult = testService.submitTest(testAttempt);
        assertFalse(testResult.passed());
        assertEquals(5, testResult.score());
    }
}
