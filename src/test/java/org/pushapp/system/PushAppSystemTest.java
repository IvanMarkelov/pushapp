package org.pushapp.system;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.pushapp.PushAppSystem;
import org.pushapp.mapper.SkillMapper;
import org.pushapp.mapper.UserMapper;
import org.pushapp.model.dto.*;
import org.pushapp.model.entity.enums.MuscleGroup;
import org.pushapp.model.entity.enums.ProgressionType;
import org.pushapp.model.entity.enums.RequirementType;
import org.pushapp.model.entity.enums.TrainingGroup;
import org.pushapp.model.evaluation.EvaluationResult;
import org.pushapp.model.dto.ExerciseResult;
import org.pushapp.model.evaluation.UserEvaluationProgram;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.evaluation.EvaluationSession;
import org.pushapp.model.training.TrainingSession;
import org.pushapp.model.training.UserExerciseProgress;
import org.pushapp.service.impl.ProgressManager;
import org.pushapp.service.SkillService;
import org.pushapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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
                "Assisted Hold On Bars", "Assisted Hold On Bars", 3, RequirementType.TIME, 30, 60,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        ExerciseDto holdOnBars = new PhysicalExerciseDto(ProgressionType.MAIN,
                "Hold On Bars", "Hold On Bars", 3, RequirementType.TIME, 30, 60,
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
        UserExerciseProgress trainingExercises = trainingSession.getTrainingExercises();
        assertEquals(2, trainingExercises.getSkills().size());
    }

    @Test
    public void when_userFinishedTrainingSession_then_updateUserProgress() {
        TrainingSession trainingSession = pushAppSystem.createTrainingSession(user, skillsToTrain);
        for (UserExerciseProgress.SkillProgress progress : trainingSession.getTrainingExercises().getSkills()) {
            for (ProgressDto progressDto : progress.getExerciseProgress()) {
                int repsNumber = progressDto.getCurrentValue() + 2;
                trainingSession.submitExerciseResult(progressDto.getExercise(), new ExerciseResult(progressDto.getExercise(), repsNumber));
            }
        }

        TrainingResult trainingResult = pushAppSystem.processTrainingSessionResults(user, trainingSession);
        UserExerciseProgress userExerciseProgress = pushAppSystem.getProgressForSkills(user, skillsToTrain);
        ProgressDto pushUps = userExerciseProgress.getSkills().get(0).getExerciseProgress().get(0);
        ProgressDto dips = userExerciseProgress.getSkills().get(1).getExerciseProgress().get(0);

        assertEquals(10, pushUps.getCurrentValue());
        assertEquals(32, dips.getCurrentValue());
    }

    @Test
    public void when_userFinishedTrainingSessionAndLeveledUpSkill_then_updateUserProgressAndChangeActiveExercise() {
        TrainingSession trainingSession = pushAppSystem.createTrainingSession(user, skillsToTrain);
        for (UserExerciseProgress.SkillProgress progress : trainingSession.getTrainingExercises().getSkills()) {
            for (ProgressDto progressDto : progress.getExerciseProgress()) {
                int repsNumber = progressDto.getCurrentValue() + 23;
                trainingSession.submitExerciseResult(progressDto.getExercise(), new ExerciseResult(progressDto.getExercise(), repsNumber));
            }
        }

        TrainingResult trainingResult = pushAppSystem.processTrainingSessionResults(user, trainingSession);
        UserExerciseProgress userExerciseProgress = pushAppSystem.getProgressForSkills(user, skillsToTrain);
        ProgressDto pushUps = userExerciseProgress.getSkills().get(0).getExerciseProgress().get(0);
        ProgressDto dips = userExerciseProgress.getSkills().get(1).getExerciseProgress().get(0);

        assertTrue(pushUps.isCompleted());
        assertEquals(53, dips.getCurrentValue());
    }

//    @Test
//    public void when_userRequestedEvaluation_then_correctlyEvaluateSessionResults() {
//        EvaluationSession evaluationSession = pushAppSystem.createEvaluationSession(user, skillsToTrain);
//        for (UserEvaluationProgram.SkillProgression ep : evaluationSession.getExerciseProgressions().getExerciseProgression()) {
//            int achievedReps = 7;
//            for (int i = ep.getProgression().size() - 1; i >= 0; i--) {
//                ExerciseDto currentExercise = ep.getProgression().get(i);
//                int minRepsNeeded = currentExercise.getMinimalValue();
//                if (i != 0 && minRepsNeeded > achievedReps) {
//                    achievedReps++;
//                } else {
//                    ExerciseResult exerciseResult = new ExerciseResult(currentExercise, Math.max(achievedReps, minRepsNeeded));
//                    evaluationSession.submitExerciseResult(currentExercise, exerciseResult);
//                    i--;
//                    while (i >= 0) {
//                        currentExercise = ep.getProgression().get(i--);
//                        evaluationSession.submitExerciseResult(currentExercise, new ExerciseResult(currentExercise, currentExercise.getRequiredValue()));
//                    }
//                    break;
//                }
//            }
//        }
//        EvaluationResult evaluationResult = pushAppSystem.processEvaluationSessionResult(user, evaluationSession);
//        UserExerciseProgress userExerciseProgress = pushAppSystem.getProgressForSkills(user, skillsToTrain);
//
//        List<UserExerciseProgress.SkillProgress> skills = userExerciseProgress.getSkills();
//        assertEquals(8, skills.get(0).getExerciseProgress().get(0).getCurrentValue());
//        assertEquals(8, skills.get(1).getExerciseProgress().get(0).getCurrentValue());
//        System.out.println(userExerciseProgress);
//    }
//
//    @Test
//    public void when_userRequestedEvaluationAndResultsAreBellowMinimal_then_assignBeginnerExercises() {
//        EvaluationSession evaluationSession = pushAppSystem.createEvaluationSession(user, skillsToTrain);
//        for (UserEvaluationProgram.SkillProgression ep : evaluationSession.getExerciseProgressions().getExerciseProgression()) {
//            int achievedReps = 3;
//            for (int i = ep.getProgression().size() - 1; i >= 0; i--) {
//                ExerciseDto currentExercise = ep.getProgression().get(i);
//                achievedReps++;
//                int minRepsNeeded = currentExercise.getMinimalValue();
//                if (i != 0 && minRepsNeeded > achievedReps) {
//                    achievedReps++;
//                } else {
//                    ExerciseResult exerciseResult = new ExerciseResult(currentExercise, Math.max(achievedReps, minRepsNeeded));
//                    evaluationSession.submitExerciseResult(currentExercise, exerciseResult);
//                }
//            }
//        }
//        EvaluationResult evaluationResult = pushAppSystem.processEvaluationSessionResult(user, evaluationSession);
//        UserExerciseProgress userExerciseProgress = pushAppSystem.getProgressForSkills(user, skillsToTrain);
//        List<UserExerciseProgress.SkillProgress> skills = userExerciseProgress.getSkills();
//        assertEquals(8, skills.get(0).getExerciseProgress().get(0).getCurrentValue());
//        assertEquals(30, skills.get(1).getExerciseProgress().get(0).getCurrentValue());
//        System.out.println(userExerciseProgress);
//    }
}
