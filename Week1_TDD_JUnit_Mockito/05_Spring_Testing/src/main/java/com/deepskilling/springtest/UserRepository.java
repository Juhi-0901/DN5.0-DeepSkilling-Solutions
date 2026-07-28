package com.deepskilling.springtest;

import java.util.List;
import java.util.Optional;

// public interface UserRepository extends JpaRepository<User, Long> { }
public interface UserRepository {
    Optional<User> findById(Long id);
    User save(User user);
    List<User> findByName(String name);
}
