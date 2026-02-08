package org.pushapp.provider.mock;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.model.user.User;
import org.pushapp.model.user.Progress;
import org.pushapp.provider.ProgressProvider;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class ProgressProviderMock implements ProgressProvider {

    private final Map<User, Set<Progress>> userExerciseProgress = new HashMap<>();

    @Override
    public void addProgress(User user, List<Progress> progress) {
        userExerciseProgress.computeIfAbsent(user, (x) -> new HashSet<>()).addAll(progress);
    }

    @Override
    public void updateProgress(User user, List<Progress> progress) {
        Map<String, Progress> map = new HashMap<>();
        for (Progress uep : progress) {
            map.put(uep.getExercise().getExerciseId(), uep);
        }
        Set<Progress> progresses = userExerciseProgress.get(user);
        for (Progress uep : progresses) {
            String exerciseId = uep.getExercise().getExerciseId();
            if (map.containsKey(exerciseId)) {
                uep.setValue(map.get(exerciseId).getValue());
                uep.setCompleted(map.get(exerciseId).isCompleted());
            }
        }
    }

    @Override
    public void deleteProgressForSkill(User user, List<Progress> progress) {
        Set<Skill> skillsToPurge = progress.stream().map(p -> p.getExercise().getSkill()).collect(Collectors.toSet());
        userExerciseProgress.get(user).removeIf(uep -> skillsToPurge.contains(uep.getExercise().getSkill()));
    }

    @Override
    public List<Progress> getExerciseProgress(User user, List<Exercise> exercises) {
        Set<String> exerciseIds = exercises.stream().map(Exercise::getExerciseId).collect(Collectors.toSet());
        Set<Progress> progresses = userExerciseProgress.get(user);
        return progresses.stream().filter(uep -> exerciseIds.contains(uep.getExercise().getExerciseId()))
                .toList();
    }


    @Override
    public List<Progress> getProgressOnActiveExercises(User user, List<Skill> skills) {
        Set<String> skillIds = skills.stream()
                .map(Skill::getSkillId)
                .collect(Collectors.toSet());

        Set<Progress> progresses = userExerciseProgress.get(user);
        return progresses.stream().filter(uep ->
                        skillIds.contains(uep.getExercise().getSkill().getSkillId())
                                && !uep.isCompleted())
                .toList();
    }
}
