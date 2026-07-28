package com.deepskilling.mockito;

import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

class MyServiceTest {

    // Exercise 1 - Mocking and Stubbing
    @Test
    void mockAndStub() {
        ExternalApi api = mock(ExternalApi.class);
        when(api.getData()).thenReturn("Mock Data");
        MyService svc = new MyService(api);
        assertEquals("Mock Data", svc.fetchData());
    }

    // Exercise 2 - Verify Interactions
    @Test
    void verifyInteraction() {
        ExternalApi api = mock(ExternalApi.class);
        MyService svc = new MyService(api);
        svc.fetchData();
        verify(api).getData();
    }

    // Exercise 3 - Argument Matching
    @Test
    void argumentMatching() {
        ExternalApi api = mock(ExternalApi.class);
        when(api.fetch(anyString())).thenReturn("data-x");

        MyService svc = new MyService(api);
        assertEquals("data-x", svc.fetchOne("id-1"));

        verify(api).fetch(argThat(s -> s.startsWith("id")));
    }

    // Exercise 4 - Void methods
    @Test
    void voidMethods() {
        ExternalApi api = mock(ExternalApi.class);
        doNothing().when(api).save(anyString());
        MyService svc = new MyService(api);
        svc.store("payload");
        verify(api).save("payload");
    }

    // Exercise 5 - Multiple returns
    @Test
    void multipleReturns() {
        ExternalApi api = mock(ExternalApi.class);
        when(api.getData()).thenReturn("A", "B", "C");
        MyService svc = new MyService(api);
        assertEquals("A", svc.fetchData());
        assertEquals("B", svc.fetchData());
        assertEquals("C", svc.fetchData());
    }

    // Exercise 6 - Interaction Order
    @Test
    void interactionOrder() {
        ExternalApi api = mock(ExternalApi.class);
        MyService svc = new MyService(api);
        svc.fetchData(); svc.store("s"); svc.fetchOne("id");

        InOrder inOrder = inOrder(api);
        inOrder.verify(api).getData();
        inOrder.verify(api).save("s");
        inOrder.verify(api).fetch("id");
    }

    // Exercise 7 - Void with exception
    @Test
    void voidWithException() {
        ExternalApi api = mock(ExternalApi.class);
        doThrow(new IllegalStateException("boom")).when(api).save(anyString());
        MyService svc = new MyService(api);
        assertThrows(IllegalStateException.class, () -> svc.store("x"));
    }
}
