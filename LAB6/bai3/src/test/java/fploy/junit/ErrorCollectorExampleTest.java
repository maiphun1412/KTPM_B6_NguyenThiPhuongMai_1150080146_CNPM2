package test.java.fploy.junit;

import org.junit.Assert;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ErrorCollector;

public class ErrorCollectorExampleTest {

    @Rule
    public ErrorCollector collector = new ErrorCollector();

    @Test
    public void example() {

        System.out.println("Hello");

        try {
            Assert.assertTrue("A".equals("A"));
        } catch (Throwable t) {
            collector.addError(t);
        }

        System.out.println("World!!!!");
    }
}