package org.example.commande;

import java.math.BigDecimal;

public record Produit(String reference, String nom, BigDecimal prixUnitaire, int stockDisponible) {
}
