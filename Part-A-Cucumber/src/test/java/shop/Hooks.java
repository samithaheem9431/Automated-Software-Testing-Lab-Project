
package shop;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

public class Hooks {

    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    @Before
    public void setUp() {
        world.cart = new Cart();
        world.caughtException = null;

        System.out.println("New cart created");
    }

    @After
    public void tearDown() {
        world.cart = null;
        world.caughtException = null;

        System.out.println("Cart cleaned up");
    }

    @AfterStep
    public void checkStep(Scenario scenario) {

        if (scenario.isFailed()) {

            scenario.attach(
                "Test failed: " + scenario.getName(),
                "text/plain",
                "Failure Details"
            );

            System.out.println(
                "Test failed: " + scenario.getName()
            );
        }
    }
}
