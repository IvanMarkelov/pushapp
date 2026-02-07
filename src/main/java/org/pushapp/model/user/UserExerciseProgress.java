package org.pushapp.model.user;

import lombok.Getter;
import lombok.Setter;
import org.pushapp.model.skill.Exercise;

@Getter
public class UserExerciseProgress {

    private User user;
    private Exercise exercise;
    @Setter
    private boolean completed;
    @Setter
    private int value;

    public UserExerciseProgress(User user, Exercise exercise) {
        this.user = user;
        this.exercise = exercise;
        this.value = exercise.getMinimalValue();
    }

    public UserExerciseProgress(User user, Exercise exercise, boolean completed, int value) {
        this.user = user;
        this.exercise = exercise;
        this.completed = completed;
        this.value = value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        UserExerciseProgress that = (UserExerciseProgress) o;

        if (!user.equals(that.user)) return false;
        return exercise.equals(that.exercise);
    }

    @Override
    public int hashCode() {
        int result = user.hashCode();
        result = 31 * result + exercise.hashCode();
        return result;
    }
}
