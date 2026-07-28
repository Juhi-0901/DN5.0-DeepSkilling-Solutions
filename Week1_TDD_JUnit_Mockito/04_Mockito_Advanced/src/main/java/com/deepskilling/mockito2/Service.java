package com.deepskilling.mockito2;
public class Service {
    private final Repository repository;
    public Service(Repository repository) { this.repository = repository; }
    public String processData() { return "Processed " + repository.getData(); }
}
