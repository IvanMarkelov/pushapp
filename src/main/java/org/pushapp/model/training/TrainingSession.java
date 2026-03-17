package org.pushapp.model.training;

import lombok.Getter;
import org.pushapp.model.dto.ExerciseDto;
import org.pushapp.model.dto.ExerciseResult;
import org.pushapp.model.dto.SkillDto;
import org.pushapp.model.dto.UserDto;

import java.util.*;

@Getter
public class TrainingSession {

    private final UUID sessionId;
    private final UserDto user;
    private final List<SkillDto> skills;
    private final List<TrainingStage> stages;

    public TrainingSession(UserDto user, List<SkillDto> skills, List<TrainingStage> stages) {
        sessionId = UUID.randomUUID();
        this.user = user;
        this.skills = skills;
        this.stages = stages;
    }
}
