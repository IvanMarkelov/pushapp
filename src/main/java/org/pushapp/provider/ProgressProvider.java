package org.pushapp.provider;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.model.user.User;
import org.pushapp.model.user.UserExerciseProgress;

import java.util.List;

public interface ProgressProvider {


    void addProgress(User user, List<UserExerciseProgress> progress);
    void updateProgress(User user, List<UserExerciseProgress> progress);
    void deleteProgressForSkill(User user, List<UserExerciseProgress> progress);
    List<UserExerciseProgress> getExerciseProgress(User user, List<Exercise> exercises);
    List<UserExerciseProgress> getProgressOnActiveExercises(User user, List<Skill> exercises);
}
