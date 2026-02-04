package org.pushapp.model.training.session;

import lombok.Getter;
import org.pushapp.model.skill.ExerciseProgram;
import org.pushapp.model.user.User;

import java.util.Set;

@Getter
public class EvaluationSession extends Session {

    private final Set<ExerciseProgram> exerciseProgram;

    public EvaluationSession(User user, Set<ExerciseProgram> exerciseProgram) {
        super(user);
        this.exerciseProgram = exerciseProgram;
    }
}
