package org.pushapp;

import org.pushapp.model.*;
import org.pushapp.service.DefaultTrainingEvaluator;
import org.pushapp.service.PhysicalTrainingProgramGenerator;
import org.pushapp.service.TrainingService;
import org.pushapp.service.TrainingPracticeService;
import org.pushapp.model.PhysicalExerciseResult;
import org.pushapp.model.TrainingSession;
import org.pushapp.model.user.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserTests {

    private Skill pushUps;

    @BeforeEach
    public void setup() {

        Exercise wallPushUps = new PhysicalExercise(1,
                "Wall Push-ups","Push-ups agains a wall", ExerciseType.STRENGTH, MuscleGroup.CHEST,
                false, false, false, 3,8,30);
        Exercise kneePushUps = new PhysicalExercise(1,
                "Knee Push-ups","Push-ups on the knees", ExerciseType.STRENGTH, MuscleGroup.CHEST,
                false, false, false, 3,8,30);
        Exercise standardPushUps = new PhysicalExercise(1,
                "Standard Push-ups","Standard Push-ups", ExerciseType.STRENGTH, MuscleGroup.CHEST,
                false, false, false, 3,8,30);

        pushUps = new Skill(1, SkillType.PHYSICAL, List.of(wallPushUps, kneePushUps, standardPushUps));
    }

    @Test
    public void performTrainingSession() {
        User user = new User(1, "Mike");
        Set<Skill> skillsToTrain = Set.of(pushUps);
        TrainingService trainingService = new TrainingPracticeService(new DefaultTrainingEvaluator(), new PhysicalTrainingProgramGenerator());
        TrainingSession trainingSession = trainingService.generateTrainingSession(user, skillsToTrain);
        for (Exercise e : trainingSession.getTrainingExercises()) {
            trainingSession.submitExerciseResult(new PhysicalExerciseResult(e.getId(), 10));
        }
        TrainingResult trainingResult = trainingService.submitTrainingSession(trainingSession);
    }
}
