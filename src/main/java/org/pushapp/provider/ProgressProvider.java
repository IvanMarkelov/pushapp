package org.pushapp.provider;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.model.user.Progress;
import org.pushapp.model.user.ProgressInfo;
import org.pushapp.model.user.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ProgressProvider {

    private Map<User, Progress> userProgressMap = new HashMap<>();

    public void addSkills(User user, Set<Skill> skills) {
        userProgressMap.computeIfAbsent(user, (x) -> new Progress()).addSkillsWithDefaultValues(skills);
    }

    public void updateExerciseProgress(User user, Exercise exercise, Integer achievedAmount) {
        userProgressMap.get(user).updateExerciseStats(exercise, achievedAmount);
    }

    public void updateActiveExercise(User user, Exercise exercise) {
        userProgressMap.get(user).updateActiveExerciseForSkill(exercise);
    }

    public ProgressInfo getProgressInfo(User user, Set<Skill> skills) {
        return userProgressMap.get(user).showProgressInfo(skills);
    }

    public Set<Exercise> getActiveExercises(User user, Set<Skill> skillsToTrain) {
        return userProgressMap.get(user).getActiveExercises(skillsToTrain);
    }
}
