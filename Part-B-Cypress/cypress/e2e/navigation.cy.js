
describe('SauceDemo Navigation Testing', () => {

    // Test 1: Navigate to shopping cart
    it('Should navigate to the shopping cart page', () => {

        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').type('standard_user');
        cy.get('#password').type('secret_sauce');
        cy.get('#login-button').click();

        cy.get('.shopping_cart_link').click();

        cy.url().should('include', '/cart.html');

        cy.get('.title').should('have.text', 'Your Cart');
    });

    // Test 2: Navigate between two different pages
    it('Should navigate from products to product details', () => {

        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').type('standard_user');
        cy.get('#password').type('secret_sauce');
        cy.get('#login-button').click();

        // Verify first page
        cy.url().should('include', '/inventory.html');

        cy.get('.title').should('have.text', 'Products');

        // Open product details
        cy.get('.inventory_item_name')
            .contains('Sauce Labs Backpack')
            .click();

        // Verify second page
        cy.url().should('include', '/inventory-item.html');

        cy.get('.inventory_details_name')
            .should('have.text', 'Sauce Labs Backpack');
    });

});
