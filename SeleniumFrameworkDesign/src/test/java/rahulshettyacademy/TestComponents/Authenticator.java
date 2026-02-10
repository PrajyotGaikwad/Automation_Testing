package rahulshettyacademy.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Authenticator {
    public static class Retry implements IRetryAnalyzer {
        public int count = 0;
        public static final int MAX_RETRY = 1;

        public boolean retry(ITestResult result) {
            if (count < MAX_RETRY) {
                count++;
                return true;
            }
            return false;
        }
    }
}
