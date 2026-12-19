
package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.ParameterType;
import io.cucumber.datatable.DataTable;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class CartSteps {

    private final World world;

    // Constructor injection using PicoContainer
    public CartSteps(World world) {
        this.world = world;
    }

    // Verify empty cart
    @Given("the cart is empty")
    public void theCartIsEmpty() {
        assertNotNull(world.cart);
        assertEquals(0.0, world.cart.getSubtotal(), 0.001);
    }

    // Add item
    @When("the customer adds {int} {string}")
    public void theCustomerAdds(int quantity, String item) {
        world.cart.addItem(item, quantity);
    }

    // Check quantity
    @Then("the cart should contain {int} {string}")
    public void theCartShouldContain(int quantity, String item) {
        assertEquals(quantity, world.cart.getQuantity(item));
    }

    // Remove item
    @When("the customer removes {string}")
    public void theCustomerRemoves(String item) {
        world.cart.removeItem(item);
    }

    // Check subtotal
    @Then("the cart subtotal should be {double}")
    public void theCartSubtotalShouldBe(double expected) {
        assertEquals(expected, world.cart.getSubtotal(), 0.001);
    }

    // Check shipping
    @Then("the shipping cost should be {double}")
    public void theShippingCostShouldBe(double expected) {
        assertEquals(expected, world.cart.getShipping(), 0.001);
    }

    // Check total
    @Then("the cart total should be {double}")
    public void theCartTotalShouldBe(double expected) {
        assertEquals(expected, world.cart.getTotal(), 0.001);
    }

    // Handle invalid quantity
    @When("the customer tries to add {int} {string}")
    public void theCustomerTriesToAdd(int quantity, String item) {

        world.caughtException = null;

        try {
            world.cart.addItem(item, quantity);
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    // Verify exact error message
    @Then("the error message should be {string}")
    public void theErrorMessageShouldBe(String expected) {
        assertNotNull(world.caughtException);
        assertEquals(expected, world.caughtException.getMessage());
    }

    // Verify item absence
    @Then("the cart should not contain {string}")
    public void theCartShouldNotContain(String item) {
        assertFalse(world.cart.containsItem(item));
    }

    // Add multiple products
    @When("the customer adds {int} Backpacks, {int} Notebooks and {int} Pens")
    public void theCustomerAddsProducts(
            int backpacks, int notebooks, int pens) {

        if (backpacks > 0) {
            world.cart.addItem("Backpack", backpacks);
        }

        if (notebooks > 0) {
            world.cart.addItem("Notebook", notebooks);
        }

        if (pens > 0) {
            world.cart.addItem("Pen", pens);
        }
    }

    // Apply discount code
    @When("the customer applies discount code {string}")
    public void theCustomerAppliesDiscountCode(String code) {

        world.caughtException = null;

        if (!code.equals("NONE")) {
            try {
                world.cart.applyDiscount(code);
            } catch (IllegalArgumentException e) {
                world.caughtException = e;
            }
        }
    }

    // Check discounted subtotal
    @Then("the discounted subtotal should be {double}")
    public void theDiscountedSubtotalShouldBe(double expected) {
        assertEquals(
            expected,
            world.cart.getDiscountedSubtotal(),
            0.001
        );
    }

    // Verify discount error
    @Then("the discount error should be {string}")
    public void theDiscountErrorShouldBe(String expected) {

        if (expected.equals("NONE")) {
            assertNull(world.caughtException);
        } else {
            assertNotNull(world.caughtException);
            assertEquals(
                expected,
                world.caughtException.getMessage()
            );
        }
    }

    // Data Table
    @When("the customer adds these items")
    public void theCustomerAddsTheseItems(DataTable dataTable) {

        List<Map<String, String>> rows =
                dataTable.asMaps(String.class, String.class);

        for (Map<String, String> row : rows) {

            String item = row.get("item");

            int quantity = Integer.parseInt(
                row.get("quantity")
            );

            world.cart.addItem(item, quantity);
        }
    }

    // Custom Parameter Type
    @ParameterType("\\$\\d+(?:\\.\\d{2})?")
    public Double money(String value) {
        return Double.parseDouble(value.substring(1));
    }

    // Check subtotal using money parameter
    @Then("the cart subtotal should be {money}")
    public void theCartSubtotalMoney(double expected) {
        assertEquals(
            expected,
            world.cart.getSubtotal(),
            0.001
        );
    }

    // Check total using money parameter
    @Then("the cart total should be {money}")
    public void theCartTotalMoney(double expected) {
        assertEquals(
            expected,
            world.cart.getTotal(),
            0.001
        );
    }
}
