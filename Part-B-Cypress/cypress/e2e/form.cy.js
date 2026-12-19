
describe('SauceDemo Form Testing', () => {

    it('Should submit checkout form successfully', () => {

        // Open website
        cy.visit('https://www.saucedemo.com/');

        // Login
        cy.get('#user-name').type('standard_user');
        cy.get('#password').type('secret_sauce');
        cy.get('#login-button').click();

        // Add product to cart
        cy.get('#add-to-cart-sauce-labs-backpack').click();

        // Open shopping cart
        cy.get('.shopping_cart_link').click();

        // Start checkout
        cy.get('#checkout').click();

        // Fill checkout form
        cy.get('#first-name').type('Sami');
        cy.get('#last-name').type('Thaheem');
        cy.get('#postal-code').type('54000');

        // Submit form
        cy.get('#continue').click();

        // Verify checkout overview
        cy.get('.title')
            .should('have.text', 'Checkout: Overview');

        // Complete order
        cy.get('#finish').click();

        // Verify confirmation URL
        cy.url().should('include', '/checkout-complete.html');

        // Verify success message
        cy.get('.complete-header')
            .should('be.visible')
            .and('have.text', 'Thank you for your order!');
    });

});
