Feature: Accepted order

  Scenario: Accepted order for a STANDARD customer
    Given a product "P001" named "Clavier" costing 100.00 with a stock of 10
    And a customer with STANDARD profile
    When the customer orders 2 products with reference "P001"
    Then the order is accepted
    And the receipt contains product "P001", quantity 2, total 200.00 and message "Commande confirmee"

  Scenario: Accepted order for a PREMIUM customer
    Given a product "P001" named "Clavier" costing 100.00 with a stock of 10
    And a customer with PREMIUM profile
    When the customer orders 2 products with reference "P001"
    Then the order is accepted
    And the receipt contains product "P001", quantity 2, total 180.00 and message "Commande confirmee"

  Scenario: Accepted order for a VIP customer
    Given a product "P001" named "Clavier" costing 100.00 with a stock of 10
    And a customer with VIP profile
    When the customer orders 2 products with reference "P001"
    Then the order is accepted
    And the receipt contains product "P001", quantity 2, total 160.00 and message "Commande confirmee"
