package org.example.commande;

import java.util.Optional;

public interface FournisseurProduit {
    Optional<Produit> rechercherParReference(String referenceProduit);
}
