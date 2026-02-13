package org.pushapp.model.evaluation;

import lombok.Getter;
import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.SkillDto;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
public class UserEvaluationProgram implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private final List<SkillProgression> exerciseProgression = new ArrayList<>();

    public void addProgression(SkillDto skill, List<ExerciseDto> list) {
        exerciseProgression.add(new SkillProgression(skill, list));
    }


    public static class SkillProgression {
        SkillDto skill;
        @Getter
        List<ExerciseDto> progression;

        public SkillProgression(SkillDto skill, List<ExerciseDto> progression) {
            this.skill = skill;
            this.progression = progression;
        }
    }
}
