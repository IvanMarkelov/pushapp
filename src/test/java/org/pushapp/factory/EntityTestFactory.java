package org.pushapp.factory;

import org.pushapp.model.entity.*;
import org.pushapp.model.entity.enums.MuscleGroup;
import org.pushapp.model.entity.enums.ProgressionType;
import org.pushapp.model.entity.enums.RequirementType;
import org.pushapp.model.entity.enums.TrainingGroup;

import java.util.List;

public class EntityTestFactory {

    public static Skill pushUpSkill() {
        Skill pushUps = new Skill();
        pushUps.setName("Push-ups");
        Exercise exercise1 = new PhysicalExercise(pushUps, ProgressionType.MAIN, "Wall Push-ups", "Wall Push-ups",
                3, RequirementType.REPS, 8, 30,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST), false);
        pushUps.addExercise(exercise1);
        return pushUps;
    }

    public static Skill dipsSkill() {
        Skill dips = new Skill();
        dips.setName("Dips");
        Exercise exercise2 = new PhysicalExercise(dips, ProgressionType.MAIN, "Assisted Hold On Bars", "Assisted Hold On Bars",
                3, RequirementType.TIME, 30, 60,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.TRICEPS), false);
        dips.addExercise(exercise2);
        return dips;
    }

    public static AppUser userA() {
        AppUser userA = new AppUser();
        userA.setName("Mark");
        userA.setEmail("mail@gmail.com");
        return userA;
    }

    public static AppUser userB() {
        AppUser userB = new AppUser();
        userB.setName("Pavel");
        userB.setEmail("school@protonmail.com");
        return userB;
    }
}
