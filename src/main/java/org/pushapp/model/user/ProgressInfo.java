package org.pushapp.model.user;

import lombok.AllArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProgressInfo {

    private List<ProgressEntry> stats = new ArrayList<>();


    public void addProgress(String skillName, String exerciseName, int currentAmount) {
        stats.add(new ProgressEntry(skillName, exerciseName, currentAmount));
    }

    public List<String> getSkillsInProgress() {
        return stats.stream().map(e -> e.skill).collect(Collectors.toList());
    }
    public Map<String, Integer> getExerciseStats() {
        return stats.stream().collect(Collectors.toMap(
                    k -> k.exercise, v -> v.currentAmount
        ));
    }

    @AllArgsConstructor
    class ProgressEntry {
        String skill;
        String exercise;
        int currentAmount;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (ProgressEntry pe : stats) {
            sb.append(pe.skill);
            sb.append("\n");
            sb.append(pe.exercise).append(": ").append(pe.currentAmount);
        }
        return sb.toString();
    }
}
