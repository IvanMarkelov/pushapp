package org.pushapp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.pushapp.model.skill.*;
import org.pushapp.model.user.User;
import org.pushapp.provider.ExerciseProvider;
import org.pushapp.provider.ProgressProvider;
import org.pushapp.provider.impl.ExerciseProviderImpl;
import org.pushapp.provider.impl.ProgressProviderImpl;
import org.pushapp.service.*;

import java.util.List;

public class TestBase {

    protected PushAppSystem pushAppSystem;
    protected Skill pushUps;
    protected Skill dips;
    protected User user = new User(1, "Mike");
    protected List<Skill> skillsToTrain;

    @BeforeEach
    public void setup() {
        pushUps = new Skill("1", "Push-ups");
        dips = new Skill("2", "Dips");

        Exercise wallPushUps = new PsysicalExercise("1", pushUps, ProgressionType.MAIN, "Wall Push-ups",
                3, RequirementType.REPS, 8, 30,
                TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST, MuscleGroup.BICEPS), false);
        Exercise kneePushUps = new PsysicalExercise("2", pushUps, ProgressionType.MAIN, "Knee Push-ups",
                3, RequirementType.REPS, 8, 30, List.of(wallPushUps),
                TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST, MuscleGroup.BICEPS), false);
        Exercise standardPushUps = new PsysicalExercise("3", pushUps, ProgressionType.MAIN, "Standard Push-ups",
                3, RequirementType.REPS, 8, 30, List.of(kneePushUps),
                TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST, MuscleGroup.BICEPS), false);
        pushUps.addExercises(List.of(wallPushUps, kneePushUps, standardPushUps));

        Exercise assistedHoldOnBars = new PsysicalExercise("4", dips, ProgressionType.MAIN,
                "Assisted Hold On Bars", 3, RequirementType.TIME, 30, 60,
                TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        Exercise holdOnBars = new PsysicalExercise("5", dips, ProgressionType.MAIN,
                "Hold On Bars", 3, RequirementType.TIME, 30, 60, List.of(assistedHoldOnBars),
                TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        Exercise assistedDips = new PsysicalExercise("6", dips, ProgressionType.MAIN,
                "Assisted Dips", 3, RequirementType.REPS, 8, 16, List.of(holdOnBars),
                TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        Exercise standardDips = new PsysicalExercise("7", dips, ProgressionType.MAIN,
                "Standard Dips", 3, RequirementType.REPS, 8, 16, List.of(assistedDips),
                TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        dips.addExercises(List.of(assistedHoldOnBars, holdOnBars, assistedDips, standardDips));

        skillsToTrain = List.of(pushUps, dips);


        ProgressProvider progressProvider = new ProgressProviderImpl();
        ExerciseProvider exerciseProvider = new ExerciseProviderImpl();
        for (Exercise exercise : pushUps.getExercises()) {
            exerciseProvider.addExercise(exercise);
        }
        for (Exercise exercise : dips.getExercises()) {
            exerciseProvider.addExercise(exercise);
        }

        ExerciseService exerciseService = new ExerciseService(exerciseProvider);
        ProgressManager progressManager = new ProgressManager(progressProvider);
        TrainingService trainingService = new TrainingService(new TrainingEvaluator(exerciseService), new TrainingGenerator());
        pushAppSystem = new PushAppSystem(progressManager, trainingService, exerciseService);

        pushAppSystem.learnNewSkills(user, skillsToTrain);
    }

    @Test
    public void topologicalSort() {
        Exercise assistedHoldOnBars = new PsysicalExercise("4", dips, ProgressionType.MAIN,
                "Assisted Hold On Bars", 3, RequirementType.TIME, 30, 60,
                TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        Exercise holdOnBars = new PsysicalExercise("5", dips, ProgressionType.MAIN,
                "Hold On Bars", 3, RequirementType.TIME, 30, 60, List.of(assistedHoldOnBars),
                TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        Exercise assistedDips = new PsysicalExercise("6", dips, ProgressionType.MAIN,
                "Assisted Dips", 3, RequirementType.REPS, 8, 16, List.of(holdOnBars),
                TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        Exercise standardDips = new PsysicalExercise("7", dips, ProgressionType.MAIN,
                "Standard Dips", 3, RequirementType.REPS, 8, 16, List.of(assistedDips),
                TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);

        List<Exercise> reversedOrder = List.of(standardDips, assistedDips, holdOnBars, assistedHoldOnBars);
        ExerciseService exerciseService = new ExerciseService(null);
        List<Exercise> order = exerciseService.topologicalSort(reversedOrder);
        System.out.println(reversedOrder.toString());
        System.out.println(order.toString());
    }
}
