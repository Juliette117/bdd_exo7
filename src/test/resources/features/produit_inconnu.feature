Feature: Rejection for unknown product

  Scenario: Order rejected when product is unknown
    Given no product exists for reference "P404"
    And a customer with STANDARD profile
    When the customer orders 1 product with reference "P404"
    Then the order is rejected with message "Commande refusee : produit inconnu"
