package com.example.springBoot.repository;

import com.example.springBoot.model.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserRepository extends CrudRepository<User, Integer> {
    public List<User> findByUsername(String username);

    @Query("select u from User u where u.username= :n")
    public List<User> findByName(@Param("n") String name);
}
