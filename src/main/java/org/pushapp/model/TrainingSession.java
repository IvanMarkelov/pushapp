package org.pushapp.model;

import org.pushapp.model.user.User;

import java.util.ArrayList;
import java.util.List;

public class TrainingSession extends Session {

    private List<Exercise> warmup = new ArrayList<>();
    private List<Exercise> technique;
    private List<Exercise> strength = new ArrayList<>();
    private List<Exercise> muscle;
    private List<Exercise> endurance;
    private List<Exercise> cooling = new ArrayList<>();

    public TrainingSession(long sessionId, User user, List<Exercise> trainingExercises) {
        super(sessionId, user, trainingExercises);
    }
}
