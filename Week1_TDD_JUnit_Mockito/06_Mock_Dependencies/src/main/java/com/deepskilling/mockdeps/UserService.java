package com.deepskilling.mockdeps;
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) { this.userRepository = userRepository; }
    public User getUserById(Long id) { return userRepository.findById(id).orElse(null); }
    public User saveUser(User u)     { return userRepository.save(u); }
}
