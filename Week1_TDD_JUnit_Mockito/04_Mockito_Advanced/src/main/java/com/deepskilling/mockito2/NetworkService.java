package com.deepskilling.mockito2;
public class NetworkService {
    private final NetworkClient client;
    public NetworkService(NetworkClient client) { this.client = client; }
    public String connectToServer() { return "Connected to " + client.connect(); }
}
