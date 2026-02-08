package org.pushapp.service;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.model.training.TrainingResult;
import org.pushapp.model.user.ProgressInfo;
import org.pushapp.model.user.User;
import org.pushapp.model.user.Progress;
import org.pushapp.provider.ProgressProvider;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProgressManager {

    private final ProgressProvider progressProvider;

    public ProgressManager(ProgressProvider progressProvider) {
        this.progressProvider = progressProvider;
    }

    public void addNewSkillsToProgress(User user, List<Exercise> beginnerExercises) {
        List<Progress> initialProgresses = new ArrayList<>();
        for (Exercise exercise : beginnerExercises) {
            initialProgresses.add(new Progress(user, exercise));
        }
        progressProvider.addProgress(user, initialProgresses);
    }

    public void updateProgress(User user, TrainingResult result) {
        List<Progress> updatedExercises = new ArrayList<>();
        for (Map.Entry<Exercise, Integer> updated : result.getUpdated().entrySet()) {
            Exercise exercise = updated.getKey();
            Integer achievedAmount = updated.getValue();
            updatedExercises.add(new Progress(user, exercise,
                    exercise.getRequiredValue() <= achievedAmount, achievedAmount));
        }
        progressProvider.updateProgress(user, updatedExercises);

        List<Progress> unlockedExercises = new ArrayList<>();
        for (Exercise unlocked : result.getUnlocked()) {
            unlockedExercises.add(new Progress(user, unlocked));
        }
        if (unlockedExercises.isEmpty()) return;
        progressProvider.addProgress(user, unlockedExercises);
    }

    public void addEvaluationResults(User user, TrainingResult result) {
        List<Progress> updatedExercises = new ArrayList<>();
        for (Map.Entry<Exercise, Integer> updated : result.getUpdated().entrySet()) {
            Exercise exercise = updated.getKey();
            Integer achievedAmount = updated.getValue();
            updatedExercises.add(new Progress(user, exercise,
                    exercise.getRequiredValue() <= achievedAmount, achievedAmount));
        }
        progressProvider.deleteProgressForSkill(user, updatedExercises);
        progressProvider.addProgress(user, updatedExercises);
    }

    public ProgressInfo viewProgress(User user, List<List<Exercise>> exercises) {
        ProgressInfo progressInfo = new ProgressInfo();
        for (List<Exercise> progression : exercises) {
            List<Progress> exerciseProgress = progressProvider.getExerciseProgress(user, progression);
            for (Progress uep : exerciseProgress) {
                progressInfo.addProgress(uep.getExercise().getSkill().getSkillId(), uep.getExercise().getTitle(), uep.getValue());
            }
        }
        return progressInfo;
    }

    public Map<Exercise, Integer> getCurrentUserExercisesForSkills(User user, List<Skill> skills) {
        List<Progress> progressOnActiveExercises = progressProvider.getProgressOnActiveExercises(user, skills);
        Map<Exercise, Integer> result = new HashMap<>();
        for (Progress uep : progressOnActiveExercises) {
            result.put(uep.getExercise(), uep.getValue());
        }
        return result;
    }
}
