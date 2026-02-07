package org.pushapp.provider.impl;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.model.user.User;
import org.pushapp.model.user.UserExerciseProgress;
import org.pushapp.provider.ProgressProvider;

import java.util.*;
import java.util.stream.Collectors;

public class ProgressProviderImpl implements ProgressProvider {

    private final Map<User, Set<UserExerciseProgress>> userExerciseProgress = new HashMap<>();

    @Override
    public void addProgress(User user, List<UserExerciseProgress> progress) {
        userExerciseProgress.computeIfAbsent(user, (x) -> new HashSet<>()).addAll(progress);
    }

    @Override
    public void updateProgress(User user, List<UserExerciseProgress> progress) {
        Map<String, UserExerciseProgress> map = new HashMap<>();
        for (UserExerciseProgress uep : progress) {
            map.put(uep.getExercise().getExerciseId(), uep);
        }
        Set<UserExerciseProgress> userExerciseProgresses = userExerciseProgress.get(user);
        for (UserExerciseProgress uep : userExerciseProgresses) {
            String exerciseId = uep.getExercise().getExerciseId();
            if (map.containsKey(exerciseId)) {
                uep.setValue(map.get(exerciseId).getValue());
                uep.setCompleted(map.get(exerciseId).isCompleted());
            }
        }
    }

    @Override
    public void deleteProgressForSkill(User user, List<UserExerciseProgress> progress) {
        Set<Skill> skillsToPurge = progress.stream().map(p -> p.getExercise().getSkill()).collect(Collectors.toSet());
        userExerciseProgress.get(user).removeIf(uep -> skillsToPurge.contains(uep.getExercise().getSkill()));
    }

    @Override
    public List<UserExerciseProgress> getExerciseProgress(User user, List<Exercise> exercises) {
        Set<String> exerciseIds = exercises.stream().map(Exercise::getExerciseId).collect(Collectors.toSet());
        Set<UserExerciseProgress> userExerciseProgresses = userExerciseProgress.get(user);
        return userExerciseProgresses.stream().filter(uep -> exerciseIds.contains(uep.getExercise().getExerciseId()))
                .toList();
    }


    @Override
    public List<UserExerciseProgress> getProgressOnActiveExercises(User user, List<Skill> skills) {
        Set<String> skillIds = skills.stream()
                .map(Skill::getSkillId)
                .collect(Collectors.toSet());

        Set<UserExerciseProgress> userExerciseProgresses = userExerciseProgress.get(user);
        return userExerciseProgresses.stream().filter(uep ->
                        skillIds.contains(uep.getExercise().getSkill().getSkillId())
                                && !uep.isCompleted())
                .toList();
    }
}
