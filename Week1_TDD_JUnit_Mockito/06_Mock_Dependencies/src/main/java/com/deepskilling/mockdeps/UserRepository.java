package com.deepskilling.mockdeps;
import java.util.Optional;
public interface UserRepository { Optional<User> findById(Long id); User save(User u); }
