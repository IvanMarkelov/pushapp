package org.pushapp.model.training;

import lombok.Getter;
import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.ExerciseResult;
import org.pushapp.model.dto.SkillDto;

import java.util.List;
import java.util.Map;

@Getter
public class TrainingResult {

    private List<SkillDto> skills;
    private List<ExerciseResult> updated;
    private List<ExerciseDto> unlocked;

    public TrainingResult(List<ExerciseResult> updated,
                          List<ExerciseDto> unlocked) {
        this.updated = updated;
        this.unlocked = unlocked;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("TrainingResult\n");
        sb.append("Exercises to update:\n");
        for (var ex : updated) {
            sb.append(ex.getExercise().getTitle()).append(": ").append(ex.getAchievedValue()).append("\n");
        }
        sb.append("Exercises to level up:\n");
        for (var ex : updated) {
            if (ex.getExercise().getRequiredValue() <= ex.getAchievedValue()) {
                sb.append(ex.getExercise().getTitle()).append("\n");
            }
        }
        return sb.toString();
    }
}
