package com.cognizant.mockito;

// Represents a dependency we DON'T want to actually call in tests
// (e.g., a real network call to a third-party service)
public interface ExternalApi {
    String getData();
}