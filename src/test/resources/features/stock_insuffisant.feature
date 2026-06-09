Feature: Rejection for insufficient stock

  Scenario: Order rejected when stock is insufficient
    Given a product "P001" named "Clavier" costing 100.00 with a stock of 2
    And a customer with STANDARD profile
    When the customer orders 3 products with reference "P001"
    Then the order is rejected with message "Commande refusee : stock insuffisant"
