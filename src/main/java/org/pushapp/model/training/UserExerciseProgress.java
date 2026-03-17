package org.pushapp.model.training;

import lombok.Getter;
import org.pushapp.model.dto.ProgressDto;
import org.pushapp.model.dto.SkillDto;

import java.util.ArrayList;
import java.util.List;

@Getter
public class UserExerciseProgress {
    private final List<SkillProgress> skills = new ArrayList<>();

    public void addSkillProgress(SkillDto skill, List<ProgressDto> exerciseProgress) {
        skills.add(new SkillProgress(skill, exerciseProgress));
    }

    @Getter
    public static class SkillProgress {
        SkillDto skill;
        List<ProgressDto> exerciseProgress;

        public SkillProgress(SkillDto skill, List<ProgressDto> exerciseProgress) {
            this.skill = skill;
            this.exerciseProgress = exerciseProgress;
        }

        @Override
        public String toString() {
            return "SkillProgress{" +
                    "skill=" + skill.getName() +
                    ", exerciseProgress=" + exerciseProgress +
                    '}';
        }
    }

    @Override
    public String toString() {
        return "UserProgressDto{" +
                "skills=" + skills +
                '}';
    }
}
