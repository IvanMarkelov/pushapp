package org.pushapp.progress;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.pushapp.factory.EntityTestFactory;
import org.pushapp.mapper.SkillMapper;
import org.pushapp.mapper.UserMapper;
import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.dto.UserDto;
import org.pushapp.model.training.UserExerciseProgress;
import org.pushapp.model.entity.*;
import org.pushapp.model.entity.enums.MuscleGroup;
import org.pushapp.model.entity.enums.ProgressionType;
import org.pushapp.model.entity.enums.RequirementType;
import org.pushapp.model.entity.enums.TrainingGroup;
import org.pushapp.model.evaluation.EvaluationResult;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.provider.SkillProvider;
import org.pushapp.provider.UserProvider;
import org.pushapp.service.impl.ProgressManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
public class ProgressServiceTest {

    @Autowired
    private ProgressManager progressManager;
    @Autowired
    private UserProvider userProvider;
    @Autowired
    private SkillProvider skillProvider;
    @Autowired
    private SkillMapper skillMapper;
    @Autowired
    private UserMapper userMapper;

    @BeforeEach
    public void setup() {
        AppUser user = EntityTestFactory.userA();
        userProvider.insert(user);
        Skill skill = EntityTestFactory.pushUpSkill();
        Exercise kneePushUps = new PhysicalExercise(skill, ProgressionType.MAIN, "Knee Push-ups", "Knee Push-ups",
                3, RequirementType.REPS, 8, 30,
                2, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST, MuscleGroup.BICEPS), false);
        Exercise standardPushUps = new PhysicalExercise(skill, ProgressionType.MAIN, "Standard Push-ups", "Standard Push-ups",
                3, RequirementType.REPS, 8, 30,
                3, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST, MuscleGroup.BICEPS), false);
        skill.addExercise(kneePushUps);
        skill.addExercise(standardPushUps);
        skillProvider.insert(skill);
    }

    @Test
    public void testAddNewSkillsToProgress() {
        AppUser user = userProvider.getAllUsers().get(0);
        Exercise exercise = skillProvider.getAllSkills().get(0).getExercises().get(0);

        progressManager.addNewSkillsToProgress(userMapper.mapEntityToUserDto(user),
                List.of(skillMapper.mapEntityToExerciseDto(exercise)));

        Skill skill = skillProvider.getAllSkills().get(0);
        UserExerciseProgress userExerciseProgress = progressManager.getProgressForSkills(userMapper.mapEntityToUserDto(user), List.of(skillMapper.mapEntityToSkillDto(skill)));
        assertEquals(8, userExerciseProgress.getSkills().get(0).getExerciseProgress().get(0).getCurrentValue());

//        Map<ExerciseDto, Integer> currentUserExercisesForSkills = progressManager.getProgressOnActiveExercises(userMapper.mapEntityToUserDto(user),
//                List.of(skillMapper.mapEntityToSkillDto(skillProvider.getAllSkills().get(0))));
//        assertEquals(1, currentUserExercisesForSkills.size());
    }

    @Test
    public void testUpdateProgress() {
        AppUser user = userProvider.getAllUsers().get(0);
        UserDto userDto = userMapper.mapEntityToUserDto(user);
        Exercise exercise = skillProvider.getAllSkills().get(0).getExercises().get(0);
        ExerciseDto exerciseDto = skillMapper.mapEntityToExerciseDto(exercise);

        progressManager.addNewSkillsToProgress(userDto, List.of(exerciseDto));

        Map<ExerciseDto, Integer> updatedExerciseResults = new HashMap<>();
        updatedExerciseResults.put(exerciseDto, exercise.getMinimalValue() + 5);
        TrainingResult trainingResult = new TrainingResult(updatedExerciseResults, List.of());

        progressManager.updateProgress(userDto, trainingResult);

        UserExerciseProgress userExerciseProgress = progressManager.getProgressForSkills(userDto, List.of(skillMapper.mapEntityToSkillDto(skillProvider.getAllSkills().get(0))));
        assertEquals(13, userExerciseProgress.getSkills().get(0).getExerciseProgress().get(0).getCurrentValue());
    }

    @Test
    public void testAddEvaluationResults() {
        AppUser user = userProvider.getAllUsers().get(0);
        UserDto userDto = userMapper.mapEntityToUserDto(user);
        List<SkillDto> skills = skillProvider.getAllSkills().stream().map(skillMapper::mapEntityToSkillDto).toList();
        List<ExerciseDto> exercises = skillProvider.getAllSkills().get(0).getExercises().stream().map(skillMapper::mapEntityToExerciseDto).toList();
        Map<ExerciseDto, Integer> updatedExerciseResults = new HashMap<>();
        updatedExerciseResults.put(exercises.get(0), exercises.get(0).getRequiredValue());
        updatedExerciseResults.put(exercises.get(1), exercises.get(1).getMinimalValue());

        EvaluationResult evaluationResult = new EvaluationResult(skills, updatedExerciseResults);

        progressManager.addEvaluationResults(userDto, evaluationResult);

        UserExerciseProgress userExerciseProgress = progressManager.getProgressForSkills(userDto, List.of(skillMapper.mapEntityToSkillDto(skillProvider.getAllSkills().get(0))));
        assertEquals(30, userExerciseProgress.getSkills().get(0).getExerciseProgress().get(0).getCurrentValue());
        assertEquals(8, userExerciseProgress.getSkills().get(0).getExerciseProgress().get(1).getCurrentValue());
    }
}
