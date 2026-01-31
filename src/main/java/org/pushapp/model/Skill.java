package org.pushapp.model;

import lombok.Getter;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Skill {

    @Getter
    private long skillId;
    private SkillType type;
    private List<Exercise> exercises;

    public Skill(long skillId, SkillType type, List<Exercise> exercises) {
        this.skillId = skillId;
        this.type = type;
        this.exercises = exercises;
    }

//    public Set<Exercise> getExercisesForSkillLevel(Exercise exercise) {
//        int currentLevel = exercise.getDifficultyLevel();
//        int nextLevel = exercise.getNext() != null
//                ? exercise.getNext().getDifficultyLevel()
//                : 100;
//        Set<Exercise> skillLevelExercises = new HashSet<>();
//        for (Exercise ex : exercises) {
//            if (ex.getDifficultyLevel() >= currentLevel
//                    && ex.getDifficultyLevel() < nextLevel) {
//                skillLevelExercises.add(ex);
//            }
//        }
//        return skillLevelExercises;
//    }
}
