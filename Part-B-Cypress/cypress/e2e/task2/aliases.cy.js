
describe('SauceDemo Alias Testing', () => {

    beforeEach(() => {
        cy.visit('https://www.saucedemo.com/');
    });

    it('Should reuse username field using an alias', () => {

        // Create alias
        cy.get('#user-name').as('username');

        // Access element using alias
        cy.get('@username').type('standard_user');

        // Verify entered value
        cy.get('@username')
            .should('have.value', 'standard_user');

        // Reuse alias to clear input
        cy.get('@username').clear();

        // Verify empty input
        cy.get('@username')
            .should('have.value', '');
    });

});
