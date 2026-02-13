package org.pushapp.provider.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.pushapp.model.entity.Skill;
import org.pushapp.model.entity.Exercise;
import org.pushapp.provider.ExerciseProvider;
import org.springframework.stereotype.Repository;

@Repository
public class ExerciseProviderImpl implements ExerciseProvider {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Exercise getExerciseById(Long exerciseId) {
        return entityManager.find(Exercise.class, exerciseId);
    }

    @Override
    public Exercise getLowestDifficultyExerciseForSkill(Skill skill) {
        Long skillId = skill.getSkillId();
        return entityManager.createQuery("SELECT e FROM Exercise e " +
                        "WHERE e.skill.id = ?1 AND e.progressionType = 0 " +
                        "ORDER BY e.difficultyOrder ASC LIMIT 1", Exercise.class)
                .setParameter(1, skillId)
                .getSingleResult();
    }

    @Override
    public Exercise getHigherDifficultyExercises(Exercise exercise) {
        Long exerciseId = exercise.getExerciseId();
        // TODO if difficulty does not exist will throw an exception
        Integer difficulty = exercise.getDifficultyOrder() + 1;
        return entityManager.createQuery("SELECT e FROM Exercise e " +
                        "WHERE e.difficultyOrder = ?1" +
                        "AND e.skill.id = (SELECT e2.skill.id FROM Exercise e2 WHERE e2.id = ?2) ", Exercise.class)
                .setParameter(1, difficulty)
                .setParameter(2, exerciseId)
                .getSingleResult();
    }
}
