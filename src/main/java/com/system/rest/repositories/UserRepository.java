package com.system.rest.repositories;

import com.system.rest.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    public User save(User user);
    public void delete(User user);
    public Optional<User> findByUsername(String username);
    public User findByUserName(String username);
    public List<User> findByRestId(Long restid);
    public boolean existsByUsername(String username);
}
