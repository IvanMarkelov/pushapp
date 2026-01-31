package org.pushapp.model;

import lombok.Getter;
import org.pushapp.model.user.User;

import java.util.List;
import java.util.Map;

@Getter
public abstract class Session {

    private long sessionId;
    private User user;
    private List<Exercise> trainingExercises;
    private Map<Long, ExerciseResult> results;

    public Session(long sessionId, User user, List<Exercise> trainingExercises) {
        this.user = user;
        this.trainingExercises = trainingExercises;
    }

//    public void getSessionDescription() {
//        StringBuilder sb = new StringBuilder();
//        for (Exercise ex : trainingExercises) {
//            sb.append(ex.getTitle()).append(": ");
//            for (int i = 0; i < ex.getSets(); i++) {
//                sb.append(user.getProfile().getRepsForExercise(ex));
//            }
//            sb.append("\n");
//        }
//        System.out.println("Current training session will consist of:\n" + sb);
//    }

    public void submitExerciseResult(ExerciseResult exerciseResult) {
        results.put(exerciseResult.getExerciseId(), exerciseResult);
    }
}
