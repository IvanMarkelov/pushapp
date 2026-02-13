package org.pushapp.provider.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.pushapp.model.entity.AppUser;
import org.pushapp.provider.UserProvider;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserProviderImpl implements UserProvider {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<AppUser> getAllUsers() {
        return entityManager.createQuery("SELECT u FROM AppUser u", AppUser.class).getResultList();
    }

    @Override
    public void insert(AppUser user) {
        entityManager.persist(user);
    }

    @Override
    public AppUser getUserById(Long id) {
        return entityManager.find(AppUser.class, id);
    }

    @Override
    public void delete(AppUser user) {
        entityManager.remove(user);
    }

    @Override
    public void update(AppUser user) {
        entityManager.merge(user);
    }
}
