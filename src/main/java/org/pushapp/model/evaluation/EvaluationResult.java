package org.pushapp.model.evaluation;

import lombok.Getter;
import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.SkillDto;

import java.util.List;
import java.util.Map;

@Getter
public class EvaluationResult {

    private List<SkillDto> skills;
    private Map<ExerciseDto, Integer> updated;

    public EvaluationResult(List<SkillDto> skills,
                            Map<ExerciseDto, Integer> updated) {
        this.skills = skills;
        this.updated = updated;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("TrainingResult\n");
        sb.append("Progress to add:\n");
        for (var ex : updated.entrySet()) {
            sb.append(ex.getKey().getTitle()).append(": ").append(ex.getValue()).append("\n");
        }
        return sb.toString();
    }
}
