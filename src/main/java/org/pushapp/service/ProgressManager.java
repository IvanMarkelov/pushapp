package org.pushapp.service;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.user.ProgressInfo;
import org.pushapp.model.user.User;
import org.pushapp.provider.ProgressProvider;

import java.util.Map;
import java.util.Set;

public class ProgressManager {

    private ProgressProvider progressProvider;

    public ProgressManager(ProgressProvider progressProvider) {
        this.progressProvider = progressProvider;
    }

    public void addNewSkillsToProgress(User user, Set<Skill> skills) {
        progressProvider.addSkills(user, skills);
    }

    public void updateProgress(User user, TrainingResult result) {
        for (Map.Entry<Exercise, Integer> e : result.getExerciseResults().entrySet()) {
            Exercise exercise = e.getKey();
            Integer achievedAmount = e.getValue();
            progressProvider.updateExerciseProgress(user, exercise, achievedAmount);
        }
    }

    public ProgressInfo viewProgress(User user, Set<Skill> skills) {
        return progressProvider.getProgressInfo(user, skills);
    }

    public Set<Exercise> getActiveExercises(User user, Set<Skill> skills) {
        return progressProvider.getActiveExercises(user, skills);
    }

    public Map<Exercise, Integer> getActiveExercisesStats(User user, Set<Skill> skills) {
        return progressProvider.getActiveExercisesStats(user, skills);
    }
}
