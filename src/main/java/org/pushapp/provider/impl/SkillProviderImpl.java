package org.pushapp.provider.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.pushapp.model.entity.Skill;
import org.pushapp.provider.SkillProvider;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SkillProviderImpl implements SkillProvider {

    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<Skill> getAllSkills() {
        return entityManager.createQuery("SELECT s FROM Skill s", Skill.class).getResultList();
    }

    @Override
    public void insert(Skill skill) {
        entityManager.persist(skill);
    }

    @Override
    public Skill getSkillById(Long skillId) {
        return entityManager.find(Skill.class,  skillId);
    }

    @Override
    public void delete(Skill skill) {
        entityManager.remove(skill);
    }

    @Override
    public void update(Skill skill) {
        entityManager.merge(skill);
    }
}
