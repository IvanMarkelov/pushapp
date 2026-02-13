package org.pushapp.model.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Data
public class SkillDto implements Serializable {
    private Long id;
    private String name;
    private List<ExerciseDto> exercises;

    public SkillDto(String name) {
        this.name = name;
        this.exercises = new ArrayList<>();
    }

    public void addExercise(ExerciseDto... exerciseDto) {
        exercises.addAll(Arrays.asList(exerciseDto));
    }
}
