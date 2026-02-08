package org.pushapp.model.dto;

import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class EvaluationSessionDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private final UUID sessionId;
    private final String userId;
    private final List<List<ExerciseDto>> exerciseProgression = new ArrayList<>();

    public EvaluationSessionDto(UUID sessionId, String userId) {
        this.sessionId = sessionId;
        this.userId = userId;
    }

    public void addProgression(List<ExerciseDto> list) {
        exerciseProgression.add(list);
    }
}
