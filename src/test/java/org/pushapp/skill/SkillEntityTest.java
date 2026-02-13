package org.pushapp.skill;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.pushapp.factory.EntityTestFactory;
import org.pushapp.model.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
public class SkillEntityTest {

    @Autowired
    EntityManager entityManager;

    @Test
    public void testSkillCreation() {
        Skill pushUps = EntityTestFactory.pushUpSkill();
        entityManager.persist(pushUps);
        Skill dips = EntityTestFactory.dipsSkill();
        entityManager.persist(dips);
        entityManager.flush();
        entityManager.clear();

        List<Skill> list = entityManager.createQuery("SELECT s FROM Skill s", Skill.class).getResultList();
        assertEquals(2, list.size());
        List<Exercise> ex1 = entityManager.createQuery("SELECT e FROM Exercise e", Exercise.class).getResultList();
        assertEquals(2, ex1.size());

        entityManager.remove(list.get(0));

        List<Skill> list2 = entityManager.createQuery("SELECT s FROM Skill s", Skill.class).getResultList();
        assertEquals(1, list2.size());
        List<Exercise> ex2 = entityManager.createQuery("SELECT e FROM Exercise e", Exercise.class).getResultList();
        assertEquals(1, ex2.size());

        Skill skill = list2.get(0);
        skill.setName("Updated");
        entityManager.merge(skill);

        List<Skill> list3 = entityManager.createQuery("SELECT s FROM Skill s", Skill.class).getResultList();
        assertEquals("Updated", list3.get(0).getName());
    }
}
