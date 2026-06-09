package org.example.commande;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ServiceCommande {
    private final FournisseurProduit fournisseurProduit;

    public ServiceCommande(FournisseurProduit fournisseurProduit) {
        this.fournisseurProduit = fournisseurProduit;
    }

    public RecuCommande passerCommande(Commande commande, ProfilClient profilClient) {
        Produit produit = fournisseurProduit.rechercherParReference(commande.referenceProduit())
                .orElseThrow(() -> new CommandeException("Commande refusée : produit inconnu"));

        if (commande.quantite() > produit.stockDisponible()) {
            throw new CommandeException("Commande refusée : stock insuffisant");
        }

        BigDecimal sousTotal = produit.prixUnitaire().multiply(BigDecimal.valueOf(commande.quantite()));
        BigDecimal multiplicateurRemise = BigDecimal.ONE.subtract(profilClient.tauxRemise());
        BigDecimal total = sousTotal.multiply(multiplicateurRemise).setScale(2, RoundingMode.HALF_UP);

        return new RecuCommande(
                produit.reference(),
                commande.quantite(),
                total,
                "Commande confirméÒe"
        );
    }
}
