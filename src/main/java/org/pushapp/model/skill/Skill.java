package org.pushapp.model.skill;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Skill {

    private final String skillId;
    private final String name;
    private final List<Exercise> exercises;

    public Skill(String skillId, String name) {
        this.skillId = skillId;
        this.name = name;
        exercises = new ArrayList<>();
    }

    public void addExercises(List<Exercise> exercisesToAdd) {
        exercises.addAll(exercisesToAdd);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Skill skill = (Skill) o;

        return skillId.equals(skill.skillId);
    }

    @Override
    public int hashCode() {
        return skillId.hashCode();
    }
}
