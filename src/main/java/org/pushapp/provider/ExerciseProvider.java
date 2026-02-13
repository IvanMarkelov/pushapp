package org.pushapp.provider;

import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.entity.Skill;
import org.pushapp.model.entity.Exercise;

import java.util.List;

public interface ExerciseProvider {

    Exercise getExerciseById(Long exerciseId);

    Exercise getLowestDifficultyExerciseForSkill(Skill skill);

    Exercise getHigherDifficultyExercises(Exercise exercise);
}
