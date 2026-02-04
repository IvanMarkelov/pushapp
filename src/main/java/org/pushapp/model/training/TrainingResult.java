package org.pushapp.model.training;

import lombok.Getter;
import org.pushapp.model.skill.Exercise;

import java.util.Map;
import java.util.Set;

@Getter
public class TrainingResult {

    private Map<Exercise, Integer> exerciseResults;

    public TrainingResult(Map<Exercise, Integer> exerciseResults) {
        this.exerciseResults = exerciseResults;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("TrainingResult\n");
        sb.append("Exercises to update:\n");
        for (var ex : exerciseResults.entrySet()) {
            sb.append(ex.getKey().getTitle()).append(": ").append(ex.getValue()).append("\n");
        }
        sb.append("Exercises to level up:\n");
        for (var ex : exerciseResults.entrySet()) {
            if (ex.getKey().getGoalValue() <= ex.getValue()) {
                sb.append(ex.getKey().getTitle()).append("\n");
            }
        }
        return sb.toString();
    }
}
