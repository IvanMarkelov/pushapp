package org.pushapp.progress;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.pushapp.factory.EntityTestFactory;
import org.pushapp.model.entity.*;
import org.pushapp.model.entity.enums.MuscleGroup;
import org.pushapp.model.entity.enums.ProgressionType;
import org.pushapp.model.entity.enums.RequirementType;
import org.pushapp.model.entity.enums.TrainingGroup;
import org.pushapp.provider.ProgressProvider;
import org.pushapp.provider.SkillProvider;
import org.pushapp.provider.UserProvider;
import org.pushapp.provider.impl.ProgressProviderImpl;
import org.pushapp.provider.impl.UserProviderImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(includeFilters = @ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = {ProgressProviderImpl.class,
                UserProviderImpl.class,
                SkillProvider.class}))
public class ProgressProviderTest {

    @Autowired
    private EntityManager entityManager;
    @Autowired
    private ProgressProvider progressProvider;
    @Autowired
    private UserProvider userProvider;
    @Autowired
    private SkillProvider skillProvider;

    @Test
    public void testGetAllProgressForUser() {
        AppUser userF = new AppUser();
        userF.setName("Mark");
        userProvider.insert(userF);

        Skill skill = EntityTestFactory.pushUpSkill();
        skillProvider.insert(skill);

        AppUser user = userProvider.getAllUsers().get(0);

        List<Progress> progressList = progressProvider.getProgressForUser(user);
        assertEquals(0L, progressList.size());
    }

    @Test
    public void testAddProgress() {
        AppUser userF = new AppUser();
        userF.setName("Mark");
        userProvider.insert(userF);

        Skill skill = EntityTestFactory.pushUpSkill();
        skillProvider.insert(skill);

        AppUser user = userProvider.getAllUsers().get(0);
        Exercise exercise = skillProvider.getAllSkills().get(0).getExercises().get(0);
        Progress progress = new Progress();
        progress.setUser(user);
        progress.setExercise(exercise);
        progress.setCurrentValue(exercise.getMinimalValue());
        progress.setCompleted(false);

        progressProvider.addProgress(progress);

        List<Progress> progressForUser = progressProvider.getProgressForUser(user);
        assertEquals(1L, progressForUser.size());
    }

    @Test
    public void testUpdateProgress() {
        AppUser userF = new AppUser();
        userF.setName("Mark");
        userProvider.insert(userF);

        Skill skill = EntityTestFactory.pushUpSkill();
        skillProvider.insert(skill);

        AppUser user = userProvider.getAllUsers().get(0);
        Exercise exercise = skillProvider.getAllSkills().get(0).getExercises().get(0);
        Progress progress = new Progress();
        progress.setUser(user);
        progress.setExercise(exercise);
        progress.setCurrentValue(exercise.getMinimalValue());
        progress.setCompleted(false);
        progressProvider.addProgress(progress);
        Progress progressToUpdate = progressProvider.getProgressForUser(user).get(0);
        progressToUpdate.setTotalAttempts(1);
        progressToUpdate.setCurrentValue(12);

        progressProvider.updateProgress(progressToUpdate);

        Progress progress1 = progressProvider.getProgress(progressToUpdate.getProgressId());
        assertEquals(12, progress1.getCurrentValue());
    }

    @Test
    public void testGetSkillProgressForUser() {
        AppUser user = EntityTestFactory.userA();
        userProvider.insert(user);

        Skill pushUps = EntityTestFactory.pushUpSkill();
        Exercise exercise1 = new PhysicalExercise(pushUps, ProgressionType.MAIN, "Knee Push-ups", "Knee Push-ups",
                3, RequirementType.REPS, 8, 30,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST), false);
        pushUps.addExercise(exercise1);
        skillProvider.insert(pushUps);

        Skill skill2 = EntityTestFactory.dipsSkill();
        skillProvider.insert(skill2);
        Progress progress = new Progress();
        progress.setUser(user);
        progress.setExercise(pushUps.getExercises().get(0));
        progress.setCurrentValue(pushUps.getExercises().get(0).getRequiredValue());
        progress.setCompleted(true);
        progressProvider.addProgress(progress);
        Progress progress2 = new Progress();
        progress2.setUser(user);
        progress2.setExercise(exercise1);
        progress2.setCurrentValue(exercise1.getMinimalValue());
        progress2.setCompleted(false);
        progressProvider.addProgress(progress2);
        Progress progress3 = new Progress();
        progress3.setUser(user);
        progress3.setExercise(skill2.getExercises().get(0));
        progress3.setCurrentValue(skill2.getExercises().get(0).getMinimalValue());
        progress3.setCompleted(false);
        progressProvider.addProgress(progress3);

        List<Progress> progresses = progressProvider.getProgressOnSkill(user, pushUps);

        assertEquals(2, progresses.size());
    }

    @Test
    public void testGetExerciseProgressForUser() {
        AppUser userF = new AppUser();
        userF.setName("Mark");
        userProvider.insert(userF);

        Skill skill = EntityTestFactory.pushUpSkill();
        skillProvider.insert(skill);

        AppUser user = userProvider.getAllUsers().get(0);
        Exercise exercise = skillProvider.getAllSkills().get(0).getExercises().get(0);
        Progress progress = new Progress();
        progress.setUser(user);
        progress.setExercise(exercise);
        progress.setCurrentValue(15);
        progress.setCompleted(false);
        progressProvider.addProgress(progress);

        Progress exerciseProgress = progressProvider.getProgressByUserAndExercise(user, exercise);
        assertEquals(15, exerciseProgress.getCurrentValue());
    }

    @Test
    public void testRemoveProgress() {
        AppUser userF = new AppUser();
        userF.setName("Mark");
        userProvider.insert(userF);

        Skill skill = EntityTestFactory.pushUpSkill();
        skillProvider.insert(skill);

        AppUser user = userProvider.getAllUsers().get(0);
        Exercise exercise = skillProvider.getAllSkills().get(0).getExercises().get(0);
        Progress progress = new Progress();
        progress.setUser(user);
        progress.setExercise(exercise);
        progress.setCurrentValue(15);
        progress.setCompleted(false);
        progressProvider.addProgress(progress);
        assertEquals(1, progressProvider.getProgressForUser(user).size());

        progressProvider.deleteProgress(progress);

        assertEquals(0, progressProvider.getProgressForUser(user).size());
    }

    @Test
    public void testRemoveProgressForSkill() {
        AppUser user = EntityTestFactory.userA();
        userProvider.insert(user);

        Skill skill1 = EntityTestFactory.pushUpSkill();

        Exercise exercise1 = new PhysicalExercise(skill1, ProgressionType.MAIN, "Knee Push-ups", "Knee Push-ups",
                3, RequirementType.REPS, 8, 30,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST), false);
        skill1.addExercise(exercise1);
        skillProvider.insert(skill1);
        Skill skill2 = EntityTestFactory.dipsSkill();
        skillProvider.insert(skill2);
        Progress progress = new Progress();
        progress.setUser(user);
        progress.setExercise(skill1.getExercises().get(0));
        progress.setCurrentValue(skill1.getExercises().get(0).getRequiredValue());
        progress.setCompleted(true);
        progressProvider.addProgress(progress);
        Progress progress2 = new Progress();
        progress2.setUser(user);
        progress2.setExercise(exercise1);
        progress2.setCurrentValue(exercise1.getMinimalValue());
        progress2.setCompleted(false);
        progressProvider.addProgress(progress2);
        Progress progress3 = new Progress();
        progress3.setUser(user);
        progress3.setExercise(skill2.getExercises().get(0));
        progress3.setCurrentValue(skill2.getExercises().get(0).getMinimalValue());
        progress3.setCompleted(false);
        progressProvider.addProgress(progress3);
        List<Progress> progressForUser = progressProvider.getProgressForUser(user);
        assertEquals(3, progressForUser.size());

        progressProvider.deleteProgressForSkill(user, skill1);

        List<Progress> progressForUser2 = progressProvider.getProgressForUser(user);
        assertEquals(1, progressForUser2.size());
    }

    @Test
    public void testGetProgressOnActiveExercises() {
        AppUser user = EntityTestFactory.userA();
        userProvider.insert(user);

        Skill skill = EntityTestFactory.pushUpSkill();

        Exercise exercise = new PhysicalExercise(skill, ProgressionType.MAIN, "Knee Push-ups", "Knee Push-ups",
                3, RequirementType.REPS, 8, 30,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST), false);
        skill.addExercise(exercise);
        skillProvider.insert(skill);

        Progress progress = new Progress();
        progress.setUser(user);
        progress.setExercise(skill.getExercises().get(0));
        progress.setCurrentValue(skill.getExercises().get(0).getRequiredValue());
        progress.setCompleted(true);
        progressProvider.addProgress(progress);
        Progress progress2 = new Progress();
        progress2.setUser(user);
        progress2.setExercise(exercise);
        progress2.setCurrentValue(15);
        progress2.setCompleted(false);
        progressProvider.addProgress(progress2);

        Progress progressActive = progressProvider.getProgressOnActiveExercises(user, skill);
        assertEquals(15, progressActive.getCurrentValue());
    }
}
