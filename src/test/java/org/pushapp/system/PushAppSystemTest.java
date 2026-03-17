package org.pushapp.system;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.pushapp.handler.PushAppSystem;
import org.pushapp.mapper.SkillMapper;
import org.pushapp.mapper.UserMapper;
import org.pushapp.model.dto.*;
import org.pushapp.model.entity.enums.MuscleGroup;
import org.pushapp.model.entity.enums.ProgressionType;
import org.pushapp.model.entity.enums.RequirementType;
import org.pushapp.model.entity.enums.TrainingGroup;
import org.pushapp.model.training.*;
import org.pushapp.service.SkillService;
import org.pushapp.service.UserService;
import org.pushapp.service.impl.ProgressManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
public class PushAppSystemTest {

    @Autowired
    private UserService userService;
    @Autowired
    private SkillService skillService;
    @Autowired
    private ProgressManager progressManager;

    @Autowired
    protected UserMapper userMapper;
    @Autowired
    protected SkillMapper skillMapper;

    @Autowired
    protected PushAppSystem pushAppSystem;
    protected SkillDto pushUps;
    protected SkillDto dips;
    protected UserDto user;
    protected List<SkillDto> skillsToTrain;

    @BeforeEach
    public void setup() {
        user = new UserDto("Mike");
        userService.addUser(user);

        pushUps = new SkillDto("Push-ups");
        dips = new SkillDto("Dips");

        ExerciseDto wallPushUps = new PhysicalExerciseDto(ProgressionType.MAIN, "Wall Push-ups", "Wall Push-ups",
                3, RequirementType.REPS, 8, 30,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST, MuscleGroup.BICEPS), false);
        ExerciseDto kneePushUps = new PhysicalExerciseDto(ProgressionType.MAIN, "Knee Push-ups", "Knee Push-ups",
                3, RequirementType.REPS, 8, 30,
                2, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST, MuscleGroup.BICEPS), false);
        ExerciseDto standardPushUps = new PhysicalExerciseDto(ProgressionType.MAIN, "Standard Push-ups", "Standard Push-ups",
                3, RequirementType.REPS, 8, 30,
                3, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST, MuscleGroup.BICEPS), false);
        pushUps.addExercise(wallPushUps, kneePushUps, standardPushUps);

        ExerciseDto assistedHoldOnBars = new PhysicalExerciseDto(ProgressionType.MAIN,
                "Assisted Hold On Bars", "Assisted Hold On Bars", 3, RequirementType.SEC, 30, 60,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        ExerciseDto holdOnBars = new PhysicalExerciseDto(ProgressionType.MAIN,
                "Hold On Bars", "Hold On Bars", 3, RequirementType.SEC, 30, 60,
                2, TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        ExerciseDto assistedDips = new PhysicalExerciseDto(ProgressionType.MAIN,
                "Assisted Dips", "Assisted Dips", 3, RequirementType.REPS, 8, 16,
                3, TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        ExerciseDto standardDips = new PhysicalExerciseDto(ProgressionType.MAIN,
                "Standard Dips", "Standard Dips", 3, RequirementType.REPS, 8, 16,
                4, TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        dips.addExercise(assistedHoldOnBars, holdOnBars, assistedDips, standardDips);

        skillService.addSkill(pushUps);
        skillService.addSkill(dips);

        user = userService.findAllUsers().get(0);
        skillsToTrain = skillService.findAllSkills();

        pushAppSystem.addSkillsToTrain(user, skillsToTrain);
    }

    @Test
    public void when_userAddedSkillsToLearn_then_profileIsUpdatedWithDefaultSkillLevel() {
        UserDto newUser = new UserDto("Steve");
        userService.addUser(newUser);

        newUser = userService.findAllUsers().get(1);

        List<SkillDto> skills = skillService.findAllSkills();
        pushAppSystem.addSkillsToTrain(newUser, skills);

        UserExerciseProgress userExerciseProgress = pushAppSystem.getProgressForSkills(newUser, skills);
        assertEquals(2, userExerciseProgress.getSkills().size());
    }

    @Test
    public void when_userRequestedTrainingSession_then_generateTrainingSession() {
        TrainingSession trainingSession = pushAppSystem.createTrainingSession(user, skillsToTrain);
        List<SkillDto> skills = trainingSession.getSkills();
        assertEquals(2, skills.size());
    }

    @Test
    public void when_userFinishedTrainingSession_then_updateUserProgress() {
        TrainingSession trainingSession = pushAppSystem.createTrainingSession(user, skillsToTrain);
        Map<String, Integer> exerciseResults = new HashMap<>();
        TrainingSubmission trainingSubmission = new TrainingSubmission(trainingSession.getSessionId(),
                trainingSession.getUser(), exerciseResults);
        for (TrainingStage ts : trainingSession.getStages()) {
            for (ExerciseDto ex : ts.exercises()) {
                int repsNumber = ex.getCurrentAmount() + 2;
                trainingSubmission.submitExerciseResult(ex.getExerciseId(), repsNumber);
            }
        }

        TrainingResult trainingResult = pushAppSystem.processTrainingSessionResults(user, trainingSubmission);
        UserExerciseProgress userExerciseProgress = pushAppSystem.getProgressForSkills(user, skillsToTrain);
        ProgressDto pushUps = userExerciseProgress.getSkills().get(0).getExerciseProgress().get(0);
        ProgressDto dips = userExerciseProgress.getSkills().get(1).getExerciseProgress().get(0);

        assertEquals(10, pushUps.getCurrentValue());
        assertEquals(32, dips.getCurrentValue());
    }

    @Test
    public void when_userFinishedTrainingSessionAndLeveledUpSkill_then_updateUserProgressAndChangeActiveExercise() {
        TrainingSession trainingSession = pushAppSystem.createTrainingSession(user, skillsToTrain);
        Map<String, Integer> exerciseResults = new HashMap<>();
        TrainingSubmission trainingSubmission = new TrainingSubmission(trainingSession.getSessionId(),
                trainingSession.getUser(), exerciseResults);
        for (TrainingStage ts : trainingSession.getStages()) {
            for (ExerciseDto ex : ts.exercises()) {
                int repsNumber = ex.getCurrentAmount() + 23;
                trainingSubmission.submitExerciseResult(ex.getExerciseId(), repsNumber);
            }
        }

        TrainingResult trainingResult = pushAppSystem.processTrainingSessionResults(user, trainingSubmission);
        UserExerciseProgress userExerciseProgress = pushAppSystem.getProgressForSkills(user, skillsToTrain);
        ProgressDto pushUps = userExerciseProgress.getSkills().get(0).getExerciseProgress().get(0);
        ProgressDto dips = userExerciseProgress.getSkills().get(1).getExerciseProgress().get(0);

        assertTrue(pushUps.isCompleted());
        assertEquals(53, dips.getCurrentValue());
    }
}
