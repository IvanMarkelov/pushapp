package org.pushapp.provider;

import org.pushapp.model.entity.AppUser;
import org.pushapp.model.entity.Exercise;
import org.pushapp.model.entity.Progress;
import org.pushapp.model.entity.Skill;

import java.util.List;

public interface ProgressProvider {

    List<Progress> getProgressForUser(AppUser user);
    void addProgress(Progress progress);
    void updateProgress(Progress progress);
    Progress getProgress(Long progressId);
    void deleteProgressForSkill(AppUser user, Skill skill);
    void deleteProgress(Progress progress);
    Progress getProgressByUserAndExercise(AppUser user, Exercise exercise);
    Progress getProgressOnActiveExercises(AppUser user, Skill skill);
    List<Progress> getProgressOnSkill(AppUser user, Skill skill);
    List<Progress> getAllProgress(AppUser user);
}
