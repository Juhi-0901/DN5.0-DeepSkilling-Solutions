package com.deepskilling.mockdeps;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/** Exercise 1: Mocking a Service Dependency in Controller Test. */
class UserControllerTest {
    @Test
    void controllerFetchesUserViaService() {
        UserService service = mock(UserService.class);
        when(service.getUserById(1L)).thenReturn(new User(1L, "Raktim"));

        UserController controller = new UserController(service);
        User u = controller.getUser(1L);
        assertEquals("Raktim", u.getName());
        verify(service).getUserById(1L);
    }
}
