package org.pushapp.model.evaluation;

import lombok.Getter;
import org.pushapp.model.Session;
import org.pushapp.model.dto.UserDto;

@Getter
public class EvaluationSession extends Session {

    private final UserEvaluationProgram exerciseProgressions;

    public EvaluationSession(UserDto user, UserEvaluationProgram exerciseProgressions) {
        super(user);
        this.exerciseProgressions = exerciseProgressions;
    }
}
