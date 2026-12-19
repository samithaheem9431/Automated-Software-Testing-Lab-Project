describe('SauceDemo Login Testing', () => {

    // Test 1: Valid Login
    it('Should login with valid credentials', () => {

        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').type('standard_user');

        cy.get('#password').type('secret_sauce');

        cy.get('#login-button').click();

        cy.url().should('include', '/inventory.html');

        cy.get('.title').should('have.text', 'Products');
    });

    // Test 2: Invalid Password
    it('Should show error for incorrect password', () => {

        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').type('standard_user');

        cy.get('#password').type('wrong_password');

        cy.get('#login-button').click();

        cy.get('[data-test="error"]')
            .should('be.visible')
            .and('contain.text', 'Username and password do not match');
    });

    // Test 3: Empty Credentials
    it('Should show validation for empty fields', () => {

        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').should('have.value', '');

        cy.get('#password').should('have.value', '');

        cy.get('#login-button').click();

        cy.get('[data-test="error"]')
            .should('be.visible')
            .and('contain.text', 'Username is required');
    });

});
