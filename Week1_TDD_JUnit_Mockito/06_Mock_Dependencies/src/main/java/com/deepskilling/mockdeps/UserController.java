package com.deepskilling.mockdeps;

/** Deliberately kept framework-free - the annotations would map to Spring. */
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) { this.userService = userService; }
    public User getUser(Long id) { return userService.getUserById(id); }
    public User createUser(User user) { return userService.saveUser(user); }
}
