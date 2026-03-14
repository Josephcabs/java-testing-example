package demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class GoogleNavigationJUnitTest {
    @Test
    void googleHomePageLoads() {
        String title = BrowserHelper.openGoogleAndGetTitle();
        assertTrue(title.contains("Google"));
    }
}
