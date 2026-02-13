package org.pushapp.user;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.pushapp.factory.EntityTestFactory;
import org.pushapp.model.entity.AppUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
public class UserEntityTest {

    @Autowired
    EntityManager entityManager;

    @Test
    public void testUserCreationAndDeletion() {
        AppUser userA = EntityTestFactory.userA();
        AppUser userB = EntityTestFactory.userB();
        entityManager.persist(userA);
        entityManager.persist(userB);

        userA.setName("Matthew");
        entityManager.persist(userA);

        List<AppUser> list = entityManager.createQuery("SELECT u FROM AppUser u", AppUser.class).getResultList();
        assertEquals(2, list.size());

        entityManager.remove(userA);

        List<AppUser> list2 = entityManager.createQuery("SELECT u FROM AppUser u", AppUser.class).getResultList();
        assertEquals(1, list2.size());
    }
}
