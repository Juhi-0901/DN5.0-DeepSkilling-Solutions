package com.deepskilling.mockdeps;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/** Exercise 2: Mocking a Repository in a Service test. */
@ExtendWith(MockitoExtension.class)
class UserServiceUnitTest {
    @Mock UserRepository repo;
    @InjectMocks UserService service;

    @Test
    void returnsUser_whenFound() {
        when(repo.findById(2L)).thenReturn(Optional.of(new User(2L, "Juhi")));
        assertEquals("Juhi", service.getUserById(2L).getName());
    }

    @Test
    void returnsNull_whenMissing() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertNull(service.getUserById(99L));
    }
}
