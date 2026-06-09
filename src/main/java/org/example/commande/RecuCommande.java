package org.example.commande;

import java.math.BigDecimal;

public record RecuCommande(String referenceProduit, int quantite, BigDecimal montantTotal, String messageConfirmation) {
}
