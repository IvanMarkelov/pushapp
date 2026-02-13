package org.pushapp.progress;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.pushapp.factory.EntityTestFactory;
import org.pushapp.model.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
public class ProgressEntityTest {

    @Autowired
    EntityManager entityManager;

    @Test
    public void testProgressEntity() {
        AppUser user = EntityTestFactory.userA();
        entityManager.persist(user);
        Skill skill = EntityTestFactory.pushUpSkill();
        entityManager.persist(skill);

        List<Exercise> exercises = entityManager.createQuery("SELECT p FROM Exercise p", Exercise.class).getResultList();
        List<AppUser> users = entityManager.createQuery("SELECT p FROM AppUser p", AppUser.class).getResultList();

        Progress progress = new Progress();
        progress.setUser(users.get(0));
        progress.setExercise(exercises.get(0));

        entityManager.persist(progress);

        List<Progress> list = entityManager.createQuery("SELECT p FROM Progress p", Progress.class).getResultList();

        assertEquals(1, list.size());
    }
}
