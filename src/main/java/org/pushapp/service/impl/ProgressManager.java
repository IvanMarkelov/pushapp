package org.pushapp.service.impl;

import org.pushapp.mapper.ProgressMapper;
import org.pushapp.mapper.SkillMapper;
import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.ExerciseResult;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.dto.UserDto;
import org.pushapp.model.entity.AppUser;
import org.pushapp.model.entity.Exercise;
import org.pushapp.model.entity.Progress;
import org.pushapp.model.entity.Skill;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// TODO it feels like training evaluation should work directly with progress manager
@Service
@Transactional
public class ProgressManager implements ProgressService {

    private final ProgressProvider progressProvider;
    private final ExerciseProvider exerciseProvider;
    private final UserProvider userProvider;
    private final SkillProvider skillProvider;
    private final ProgressMapper progressMapper;
    private final SkillMapper skillMapper;

    public ProgressManager(ProgressProvider progressProvider,
                           ExerciseProvider exerciseProvider,
                           UserProvider userProvider,
                           SkillProvider skillProvider,
                           ProgressMapper progressMapper,
                           SkillMapper skillMapper) {
        this.progressProvider = progressProvider;
        this.exerciseProvider = exerciseProvider;
        this.userProvider = userProvider;
        this.skillProvider = skillProvider;
        this.progressMapper = progressMapper;
        this.skillMapper = skillMapper;
    }

    public void addNewSkillsToProgress(UserDto user, List<ExerciseDto> beginnerExercises) {
        AppUser appUser = userProvider.getUserById(user.getId());
        for (ExerciseDto exercise : beginnerExercises) {
            Progress progress = new Progress();
            progress.setUser(appUser);
            Exercise exerciseById = exerciseProvider.getExerciseById(Long.valueOf(exercise.getExerciseId()));
            progress.setExercise(exerciseById);
            progress.setCurrentValue(exercise.getMinimalAmount());
            progressProvider.addProgress(progress);
        }
    }

    public void updateProgress(UserDto userDto, TrainingResult result) {
        AppUser user = userProvider.getUserById(userDto.getId());
        for (ExerciseResult updated : result.getUpdated()) {
            String exerciseId = updated.getExercise().getExerciseId();
            int achievedValue = updated.getAchievedValue();
            Exercise exercise = exerciseProvider.getExerciseById(Long.valueOf(exerciseId));
            Progress progress = progressProvider.getProgressByUserAndExercise(user, exercise);

            progress.setCurrentValue(achievedValue);
            progress.setCompleted(achievedValue >= exercise.getRequiredValue());
            progress.setTotalAttempts(progress.getTotalAttempts() + 1);
            progress.setLastAttempted(LocalDate.now());
            progressProvider.updateProgress(progress);
        }

        for (ExerciseDto unlocked : result.getUnlocked()) {
            Progress progress = new Progress();
            progress.setUser(user);
            Exercise exerciseById = exerciseProvider.getExerciseById(Long.valueOf(unlocked.getExerciseId()));
            progress.setExercise(exerciseById);
            progress.setCurrentValue(unlocked.getMinimalAmount());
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

    @Override
    public UserExerciseProgress getProgressForUser(UserDto user) {
        AppUser userById = userProvider.getUserById(user.getId());
        UserExerciseProgress userExerciseProgress = new UserExerciseProgress();
        List<Progress> progressForUser = progressProvider.getProgressForUser(userById);
        Map<Skill, List<Progress>> skillProgress = new HashMap<>();
        progressForUser.forEach(e -> {
            Skill skill = e.getExercise().getSkill();
            if (skillProgress.containsKey(skill)) {
                skillProgress.get(skill).add(e);
            } else {
                List<Progress> progress = new ArrayList<>();
                progress.add(e);
                skillProgress.put(skill, progress);
            }
        });
        skillProgress.keySet().forEach(skill -> userExerciseProgress.addSkillProgress(
                skillMapper.mapEntityToSkillDto(skill),
                skillProgress.get(skill).stream().map(progressMapper::mapEntityToUserDto).collect(Collectors.toList()))
        );
        return userExerciseProgress;
    }
}
