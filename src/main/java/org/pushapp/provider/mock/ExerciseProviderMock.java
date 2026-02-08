package org.pushapp.provider.mock;

import org.pushapp.model.skill.*;
import org.pushapp.provider.ExerciseProvider;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ExerciseProviderMock implements ExerciseProvider {

    private final Map<Skill, List<Exercise>> skillExerciseMap = new HashMap<>();

    public ExerciseProviderMock() {
        Skill pushUps = new Skill("1", "Push-ups");
        Skill dips = new Skill("2", "Dips");

        Exercise wallPushUps = new PhysicalExercise("1", pushUps, ProgressionType.MAIN, "Wall Push-ups", "Wall Push-ups",
                3, RequirementType.REPS, 8, 30,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST, MuscleGroup.BICEPS), false);
        Exercise kneePushUps = new PhysicalExercise("2", pushUps, ProgressionType.MAIN, "Knee Push-ups", "Knee Push-ups",
                3, RequirementType.REPS, 8, 30,
                2, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST, MuscleGroup.BICEPS), false);
        Exercise standardPushUps = new PhysicalExercise("3", pushUps, ProgressionType.MAIN, "Standard Push-ups", "Standard Push-ups",
                3, RequirementType.REPS, 8, 30,
                3, TrainingGroup.STRENGTH, List.of(MuscleGroup.CHEST, MuscleGroup.BICEPS), false);
        pushUps.addExercises(List.of(wallPushUps, kneePushUps, standardPushUps));

        Exercise assistedHoldOnBars = new PhysicalExercise("4", dips, ProgressionType.MAIN,
                "Assisted Hold On Bars", "Assisted Hold On Bars", 3, RequirementType.TIME, 30, 60,
                1, TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        Exercise holdOnBars = new PhysicalExercise("5", dips, ProgressionType.MAIN,
                "Hold On Bars", "Hold On Bars", 3, RequirementType.TIME, 30, 60,
                2, TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        Exercise assistedDips = new PhysicalExercise("6", dips, ProgressionType.MAIN,
                "Assisted Dips", "Assisted Dips", 3, RequirementType.REPS, 8, 16,
                3, TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        Exercise standardDips = new PhysicalExercise("7", dips, ProgressionType.MAIN,
                "Standard Dips", "Standard Dips", 3, RequirementType.REPS, 8, 16,
                4, TrainingGroup.STRENGTH, List.of(MuscleGroup.BACK, MuscleGroup.TRICEPS), false);
        dips.addExercises(List.of(assistedHoldOnBars, holdOnBars, assistedDips, standardDips));

        skillExerciseMap.put(pushUps, pushUps.getExercises());
        skillExerciseMap.put(dips, dips.getExercises());
    }

    @Override
    public void addExercise(Exercise exercise) {
        skillExerciseMap.computeIfAbsent(exercise.getSkill(), (x) -> new ArrayList<>()).add(exercise);
    }

    @Override
    public List<Exercise> getLowestDifficultyExercisesForSkill(Skill skill) {
        List<Exercise> exercises = skillExerciseMap.get(skill);
        return exercises.stream()
                .filter(ex -> ex.getDifficultyOrder() == 1)
                .toList();
    }

    @Override
    public List<Exercise> getHighestDifficultyExercisesForSkill(Skill skill) {
        List<Exercise> exercises = skillExerciseMap.get(skill);
        OptionalInt max = exercises.stream()
                .mapToInt(Exercise::getDifficultyOrder)
                .max();
        int maxDifficulty = max.orElse(1);
        return exercises.stream()
                .filter(ex -> ex.getDifficultyOrder() == maxDifficulty)
                .toList();
    }

    @Override
    public List<Exercise> getHigherDifficultyExercises(Exercise exercise) {
        int higherDifficulty = exercise.getDifficultyOrder() + 1;
        Skill skill = exercise.getSkill();
        List<Exercise> exercises = skillExerciseMap.get(skill);
        return exercises.stream()
                .filter(ex -> ex.getDifficultyOrder() == higherDifficulty)
                .toList();
    }

    @Override
    public List<Exercise> getLowerDifficultyExercises(Exercise exercise) {
        int lowerDifficulty = exercise.getDifficultyOrder() - 1;
        Skill skill = exercise.getSkill();
        List<Exercise> exercises = skillExerciseMap.get(skill);
        return exercises.stream()
                .filter(ex -> ex.getDifficultyOrder() == lowerDifficulty)
                .toList();
    }

    @Override
    public List<Exercise> getMainExercisesForSkill(Skill skill) {
        return skillExerciseMap.get(skill).stream()
                .filter(ex -> ex.getProgressionType()
                        .equals(ProgressionType.MAIN))
                .sorted(Comparator.comparingInt(Exercise::getDifficultyOrder))
                .toList();
    }
}
