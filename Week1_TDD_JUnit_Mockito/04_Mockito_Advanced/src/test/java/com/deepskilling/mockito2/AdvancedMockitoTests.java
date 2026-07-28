package com.deepskilling.mockito2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AdvancedMockitoTests {

    // Ex 1 - DB / Repository
    @Test
    void serviceWithMockRepository() {
        Repository mockRepo = mock(Repository.class);
        when(mockRepo.getData()).thenReturn("Mock Data");
        Service svc = new Service(mockRepo);
        assertEquals("Processed Mock Data", svc.processData());
    }

    // Ex 2 - Mocking REST
    @Test
    void serviceWithMockRestClient() {
        RestClient client = mock(RestClient.class);
        when(client.getResponse()).thenReturn("Mock Response");
        ApiService api = new ApiService(client);
        assertEquals("Fetched Mock Response", api.fetchData());
    }

    // Ex 3 - Mocking File I/O
    @Test
    void serviceWithMockFileIO() {
        FileReader reader = mock(FileReader.class);
        FileWriter writer = mock(FileWriter.class);
        when(reader.read()).thenReturn("Mock File Content");
        FileService fs = new FileService(reader, writer);
        assertEquals("Processed Mock File Content", fs.processFile());
        verify(writer).write("Processed Mock File Content");
    }

    // Ex 4 - Mocking Network
    @Test
    void serviceWithMockNetworkClient() {
        NetworkClient client = mock(NetworkClient.class);
        when(client.connect()).thenReturn("Mock Connection");
        NetworkService svc = new NetworkService(client);
        assertEquals("Connected to Mock Connection", svc.connectToServer());
    }

    // Ex 5 - Multiple Return Values
    @Test
    void multipleReturnValues() {
        Repository repo = mock(Repository.class);
        when(repo.getData()).thenReturn("First Mock Data").thenReturn("Second Mock Data");
        Service svc = new Service(repo);
        assertEquals("Processed First Mock Data",  svc.processData());
        assertEquals("Processed Second Mock Data", svc.processData());
    }
}
