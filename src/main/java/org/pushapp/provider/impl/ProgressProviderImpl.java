package org.pushapp.provider.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.pushapp.model.entity.AppUser;
import org.pushapp.model.entity.Exercise;
import org.pushapp.model.entity.Progress;
import org.pushapp.model.entity.Skill;
import org.pushapp.provider.ProgressProvider;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProgressProviderImpl implements ProgressProvider {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Progress> getProgressForUser(AppUser user) {
        Long userId = user.getUserId();
        return entityManager.createQuery("SELECT p FROM Progress p WHERE p.user.id = ?1", Progress.class)
                .setParameter(1, userId)
                .getResultList();
    }

    @Override
    public void addProgress(Progress progress) {
        entityManager.persist(progress);
    }

    @Override
    public void updateProgress(Progress progress) {
        entityManager.merge(progress);
    }

    @Override
    public Progress getProgress(Long progressId) {
        return entityManager.find(Progress.class, progressId);
    }

    @Override
    public void deleteProgressForSkill(AppUser user, Skill skill) {
        Long userId = user.getUserId();
        Long skillId = skill.getSkillId();
        entityManager.createQuery("DELETE FROM Progress p JOIN Exercise e ON p.exercise.id = e.id WHERE p.user.id = ?1 AND e.skill.id = ?2")
                .setParameter(1, userId)
                .setParameter(2, skillId)
                .executeUpdate();
    }

    @Override
    public void deleteProgress(Progress progress) {
        entityManager.remove(progress);
    }

    @Override
    public Progress getProgressByUserAndExercise(AppUser user, Exercise exercise) {
        return entityManager.createQuery("SELECT p FROM Progress p " +
                        "WHERE p.user.id = ?1 AND p.exercise.id = ?2", Progress.class)
                .setParameter(1, user.getUserId())
                .setParameter(2, exercise.getExerciseId())
                .getSingleResult();
    }


    @Override
    public Progress getProgressOnActiveExercises(AppUser user, Skill skill) {
        return entityManager.createQuery("SELECT p FROM Progress p " +
                        " JOIN Exercise e ON p.exercise.id = e.id " +
                        "WHERE p.user.id = ?1 AND e.skill.id = ?2 AND p.completed = FALSE", Progress.class)
                .setParameter(1, user.getUserId())
                .setParameter(2, skill.getSkillId())
                .getSingleResult();
    }

    @Override
    public List<Progress> getProgressOnSkill(AppUser user, Skill skill) {
        return entityManager.createQuery("SELECT p FROM Progress p " +
                        "JOIN Exercise e ON p.exercise.id = e.id " +
                        "WHERE p.user.id = ?1 AND e.skill.id = ?2", Progress.class)
                .setParameter(1, user.getUserId())
                .setParameter(2, skill.getSkillId())
                .getResultList();
    }

    @Override
    public List<Progress> getAllProgress(AppUser user) {
        return entityManager.createQuery("SELECT p FROM Progress p " +
                        "JOIN Exercise e ON p.exercise.id = e.id " +
                        "WHERE p.user.id = ?1", Progress.class)
                .setParameter(1, user.getUserId())
                .getResultList();
    }
}
