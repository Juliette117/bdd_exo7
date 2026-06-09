package org.example.commande;

public record Commande(String emailClient, String referenceProduit, int quantite) {
    public Commande {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité doit etre strictement positive");
        }
    }
}
