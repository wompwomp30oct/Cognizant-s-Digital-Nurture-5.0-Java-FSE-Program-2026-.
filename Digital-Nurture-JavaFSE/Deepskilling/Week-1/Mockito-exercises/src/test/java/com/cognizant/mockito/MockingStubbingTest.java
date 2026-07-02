package com.cognizant.mockito;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class MockingStubbingTest {

    @Test
    public void testExternalApi() {
        // 1. Create a mock object for the external API — no real implementation needed
        ExternalApi mockApi = Mockito.mock(ExternalApi.class);

        // 2. Stub the method to return a predefined value whenever it's called
        when(mockApi.getData()).thenReturn("Mock Data");

        // 3. Inject the mock into the class under test
        MyService service = new MyService(mockApi);

        // Act
        String result = service.fetchData();

        // Assert
        assertEquals("Mock Data", result);
    }
}