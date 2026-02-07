package org.pushapp.model.training;

import lombok.Getter;
import org.pushapp.model.skill.Exercise;

import java.util.List;
import java.util.Map;

@Getter
public class TrainingResult {

    private Map<Exercise, Integer> updated;
    private List<Exercise> unlocked;

    public TrainingResult(Map<Exercise, Integer> updated,
                          List<Exercise> unlocked) {
        this.updated = updated;
        this.unlocked = unlocked;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("TrainingResult\n");
        sb.append("Exercises to update:\n");
        for (var ex : updated.entrySet()) {
            sb.append(ex.getKey().getTitle()).append(": ").append(ex.getValue()).append("\n");
        }
        sb.append("Exercises to level up:\n");
        for (var ex : updated.entrySet()) {
            if (ex.getKey().getRequiredValue() <= ex.getValue()) {
                sb.append(ex.getKey().getTitle()).append("\n");
            }
        }
        return sb.toString();
    }
}
