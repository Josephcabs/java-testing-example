package demo.fitnesse;

import demo.BrowserHelper;

public class GoogleNavigationFixture {
    public boolean pageTitleContainsGoogle() {
        String title = BrowserHelper.openGoogleAndGetTitle();
        return title.contains("Google");
    }
}
