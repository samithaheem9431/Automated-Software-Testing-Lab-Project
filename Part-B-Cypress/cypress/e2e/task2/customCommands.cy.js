
describe('SauceDemo Custom Command Testing', () => {

    beforeEach(() => {
        cy.visit('https://www.saucedemo.com/');
    });

    it('Should login using a custom command', () => {

        // Use reusable login command
        cy.login('standard_user', 'secret_sauce');

        // Verify successful login
        cy.url().should('include', '/inventory.html');

        cy.get('.title')
            .should('have.text', 'Products');
    });

});
