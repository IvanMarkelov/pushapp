package org.pushapp;

import org.junit.jupiter.api.BeforeEach;
import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.ExerciseProgram;
import org.pushapp.model.skill.Skill;
import org.pushapp.model.user.User;
import org.pushapp.provider.ProgressProvider;
import org.pushapp.service.ProgressManager;
import org.pushapp.service.TrainingEvaluator;
import org.pushapp.service.TrainingGenerator;
import org.pushapp.service.TrainingService;

import java.util.List;
import java.util.Set;

public class TestBase {

    protected PushAppSystem pushAppSystem;
    protected Skill pushUps;
    protected Skill dips;
    protected User user = new User(1, "Mike");
    protected Set<Skill> skillsToTrain;

    @BeforeEach
    public void setup() {
        ProgressProvider progressProvider = new ProgressProvider();
        ProgressManager progressManager = new ProgressManager(progressProvider);
        TrainingService trainingService = new TrainingService(new TrainingEvaluator(), new TrainingGenerator(progressManager));
        pushAppSystem = new PushAppSystem(progressManager, trainingService);

//        Exercise wallPushUps = new PhysicalExercise(1,
//                "Wall Push-ups","Push-ups agains a wall", ExerciseType.STRENGTH, MuscleGroup.CHEST,
//                false, false, false, 3,8,30);
//        Exercise kneePushUps = new PhysicalExercise(1,
//                "Knee Push-ups","Push-ups on the knees", ExerciseType.STRENGTH, MuscleGroup.CHEST,
//                false, false, false, 3,8,30);
//        Exercise standardPushUps = new PhysicalExercise(1,
//                "Standard Push-ups","Standard Push-ups", ExerciseType.STRENGTH, MuscleGroup.CHEST,
//                false, false, false, 3,8,30);
//
//        pushUps = new Skill(1, SkillType.PHYSICAL, List.of(wallPushUps, kneePushUps, standardPushUps));

        Exercise wallPushUps = new Exercise(1,
                "Wall Push-ups", "Push-ups agains a wall", 3, 8, 30);
        Exercise kneePushUps = new Exercise(2,
                "Knee Push-ups","Push-ups on the knees", 3,8,30);
        Exercise standardPushUps = new Exercise(3,
                "Standard Push-ups","Standard Push-ups", 3,8,30);
        ExerciseProgram pushUpsProgression = new ExerciseProgram(1, List.of(wallPushUps, kneePushUps, standardPushUps));

        // TODO Fixed progression - progression doesn't move until the main exercise progresses - how to realize that?
//        Exercise timedWallPushUps = new Exercise(4,
//                "Timed wall Push-ups", "Timed Push-ups agains a wall", 2, 30, 60);
//        Exercise timedKneePushUps = new Exercise(5,
//                "Timed knee Push-ups","Timed Push-ups on the knees", 2,30,60);
//
//        ExerciseProgram timedPushUpsProgression = new ExerciseProgram(2, List.of(timedWallPushUps, timedKneePushUps));

        pushUps = new Skill(1, "Push-ups", pushUpsProgression);

        Exercise assistedHoldOnBars = new Exercise(4,
                "assistedHoldOnBars", "assistedHoldOnBars", 3, 30, 60);
        Exercise holdOnBars = new Exercise(5,
                "holdOnBars","holdOnBars", 3,30,60);
        Exercise walkingOnBars = new Exercise(6,
                "walkingOnBars","walkingOnBars", 3,6,12);
        Exercise assistedDips = new Exercise(7,
                "assistedDips","assistedDips", 3,8,16);
        Exercise standardDips = new Exercise(8,
                "standardDips","standardDips", 3,8,16);
        ExerciseProgram dipsProgression = new ExerciseProgram(1,
                List.of(assistedHoldOnBars, holdOnBars, walkingOnBars, assistedDips, standardDips));

        dips = new Skill(2, "Dips", dipsProgression);

        skillsToTrain = Set.of(pushUps, dips);
        pushAppSystem.learnNewSkills(user, skillsToTrain);
    }
}
