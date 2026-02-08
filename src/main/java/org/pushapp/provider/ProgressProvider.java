package org.pushapp.provider;

import org.pushapp.model.skill.Exercise;
import org.pushapp.model.skill.Skill;
import org.pushapp.model.user.User;
import org.pushapp.model.user.Progress;

import java.util.List;

public interface ProgressProvider {


    void addProgress(User user, List<Progress> progress);
    void updateProgress(User user, List<Progress> progress);
    void deleteProgressForSkill(User user, List<Progress> progress);
    List<Progress> getExerciseProgress(User user, List<Exercise> exercises);
    List<Progress> getProgressOnActiveExercises(User user, List<Skill> exercises);
}
