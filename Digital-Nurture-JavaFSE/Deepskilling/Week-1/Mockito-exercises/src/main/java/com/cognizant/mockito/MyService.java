package com.cognizant.mockito;

public class MyService {

    private final ExternalApi externalApi;

    // Dependency injected via constructor — this is what makes mocking possible:
    // in tests we pass in a MOCK instead of a real ExternalApi implementation
    public MyService(ExternalApi externalApi) {
        this.externalApi = externalApi;
    }

    public String fetchData() {
        return externalApi.getData();
    }
}