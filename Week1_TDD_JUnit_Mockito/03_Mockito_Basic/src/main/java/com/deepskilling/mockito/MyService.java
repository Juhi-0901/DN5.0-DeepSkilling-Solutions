package com.deepskilling.mockito;
public class MyService {
    private final ExternalApi api;
    public MyService(ExternalApi api) { this.api = api; }
    public String fetchData() { return api.getData(); }
    public String fetchOne(String id) { return api.fetch(id); }
    public void store(String data) { api.save(data); }
}
