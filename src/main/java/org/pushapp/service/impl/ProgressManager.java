package org.pushapp.service.impl;

import org.pushapp.mapper.ProgressMapper;
import org.pushapp.mapper.SkillMapper;
import org.pushapp.mapper.UserMapper;
import org.pushapp.model.dto.*;
import org.pushapp.model.entity.AppUser;
import org.pushapp.model.entity.Exercise;
import org.pushapp.model.entity.Progress;
import org.pushapp.model.entity.Skill;
import org.pushapp.model.evaluation.EvaluationResult;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.training.UserExerciseProgress;
import org.pushapp.provider.ExerciseProvider;
import org.pushapp.provider.ProgressProvider;
import org.pushapp.provider.SkillProvider;
import org.pushapp.provider.UserProvider;
import org.pushapp.service.ProgressService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class ProgressManager implements ProgressService {

    private final ProgressProvider progressProvider;
    private final ExerciseProvider exerciseProvider;
    private final UserProvider userProvider;
    private final SkillProvider skillProvider;
    private final SkillMapper skillMapper;
    private final UserMapper userMapper;
    private final ProgressMapper progressMapper;

    public ProgressManager(ProgressProvider progressProvider,
                           ExerciseProvider exerciseProvider, UserProvider userProvider, SkillProvider skillProvider,
                           SkillMapper skillMapper,
                           UserMapper userMapper, ProgressMapper progressMapper) {
        this.progressProvider = progressProvider;
        this.exerciseProvider = exerciseProvider;
        this.userProvider = userProvider;
        this.skillProvider = skillProvider;
        this.skillMapper = skillMapper;
        this.userMapper = userMapper;
        this.progressMapper = progressMapper;
    }

    public void addNewSkillsToProgress(UserDto user, List<ExerciseDto> beginnerExercises) {
        AppUser appUser = userProvider.getUserById(user.getId());
        for (ExerciseDto exercise : beginnerExercises) {
            Progress progress = new Progress();
            progress.setUser(appUser);
            Exercise exerciseById = exerciseProvider.getExerciseById(Long.valueOf(exercise.getExerciseId()));
            progress.setExercise(exerciseById);
            progress.setCurrentValue(exercise.getMinimalValue());
            progressProvider.addProgress(progress);
        }
    }

    public void updateProgress(UserDto userDto, TrainingResult result) {
        AppUser user = userProvider.getUserById(userDto.getId());
        for (Map.Entry<ExerciseDto, Integer> updated : result.getUpdated().entrySet()) {
            Exercise exercise = exerciseProvider.getExerciseById(Long.valueOf(updated.getKey().getExerciseId()));
            Progress progress = progressProvider.getProgressByUserAndExercise(user, exercise);
            progress.setUser(user);
            progress.setExercise(exercise);
            progress.setCurrentValue(updated.getValue());
            progress.setCompleted(updated.getValue() >= updated.getKey().getRequiredValue());
            progress.setTotalAttempts(progress.getTotalAttempts() + 1);
            progress.setLastAttempted(LocalDate.now());
            progressProvider.updateProgress(progress);
        }

        for (ExerciseDto unlocked : result.getUnlocked()) {
            Progress progress = new Progress();
            progress.setUser(user);
            Exercise exerciseById = exerciseProvider.getExerciseById(Long.valueOf(unlocked.getExerciseId()));
            progress.setExercise(exerciseById);
            progress.setCurrentValue(unlocked.getMinimalValue());
            progressProvider.addProgress(progress);
        }
    }

    public void addEvaluationResults(UserDto user, EvaluationResult result) {
        AppUser appUser = userProvider.getUserById(user.getId());

        for (SkillDto skillDto : result.getSkills()) {
            progressProvider.deleteProgressForSkill(appUser, skillMapper.mapSkillDtoToEntity(skillDto));
        }

        for (Map.Entry<ExerciseDto, Integer> updated : result.getUpdated().entrySet()) {
            Progress progress = new Progress();
            progress.setUser(appUser);
            Exercise exerciseById = exerciseProvider.getExerciseById(Long.valueOf(updated.getKey().getExerciseId()));
            progress.setExercise(exerciseById);
            progress.setCurrentValue(updated.getValue());
            progress.setCompleted(updated.getValue() >= updated.getKey().getRequiredValue());
            progress.setLastAttempted(LocalDate.now());
            progressProvider.addProgress(progress);
        }
    }

    public UserExerciseProgress getProgressForSkills(UserDto userDto, List<SkillDto> skills) {
        AppUser user = userProvider.getUserById(userDto.getId());
        UserExerciseProgress userExerciseProgress = new UserExerciseProgress();
        for (SkillDto skillDto : skills) {
            Skill skill = skillProvider.getSkillById(skillDto.getId());
            List<Progress> progressOnSkill = progressProvider.getProgressOnSkill(user, skill);
            userExerciseProgress.addSkillProgress(skillDto, progressOnSkill.stream().map(progressMapper::mapEntityToUserDto).toList());
        }
        return userExerciseProgress;
    }

    public UserExerciseProgress getProgressOnActiveExercises(UserDto user, List<SkillDto> skills) {
        AppUser userById = userProvider.getUserById(user.getId());
        UserExerciseProgress userExerciseProgress = new UserExerciseProgress();
        for (SkillDto skillDto : skills) {
            Skill skill = skillProvider.getSkillById(skillDto.getId());
            Progress progress = progressProvider.getProgressOnActiveExercises(userById, skill);
            userExerciseProgress.addSkillProgress(skillDto, List.of(progressMapper.mapEntityToUserDto(progress)));
        }
        return userExerciseProgress;
    }
}
