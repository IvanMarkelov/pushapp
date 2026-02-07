package org.pushapp.model.training.session;

import lombok.Getter;
import org.pushapp.model.skill.Exercise;
import org.pushapp.model.user.User;

import java.util.List;

@Getter
public class EvaluationSession extends Session {

    private final List<List<Exercise>> exerciseProgressions;

    public EvaluationSession(User user, List<List<Exercise>> exerciseProgressions) {
        super(user);
        this.exerciseProgressions = exerciseProgressions;
    }
}
