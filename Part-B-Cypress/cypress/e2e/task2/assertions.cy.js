
describe('SauceDemo Assertion Testing', () => {

    beforeEach(() => {
        cy.visit('https://www.saucedemo.com/');
    });

    // Test 1: Visibility Assertion
    it('Should display the login button', () => {

        cy.get('#login-button')
            .should('be.visible');
    });

    // Test 2: Text Assertion
    it('Should display the correct website name', () => {

        cy.get('.login_logo')
            .should('have.text', 'Swag Labs');
    });

    // Test 3: Attribute Assertion
    it('Should have password input type', () => {

        cy.get('#password')
            .should('have.attr', 'type', 'password');
    });

    // Test 4: Negative Assertion
    it('Should not display an error before login', () => {

        cy.get('[data-test="error"]')
            .should('not.exist');
    });

});
