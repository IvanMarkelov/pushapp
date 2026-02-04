package org.pushapp.model.training.session;

import lombok.Getter;
import org.pushapp.model.skill.Exercise;
import org.pushapp.model.user.User;

import java.util.Map;

@Getter
public class TrainingSession extends Session {

    private final Map<Exercise, Integer> trainingExercises;

    public TrainingSession(User user, Map<Exercise, Integer> trainingExercises) {
        super(user);
        this.trainingExercises = trainingExercises;
    }
}
