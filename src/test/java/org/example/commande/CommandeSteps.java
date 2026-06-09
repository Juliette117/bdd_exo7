package org.example.commande;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.math.BigDecimal;
import java.util.Optional;

public class CommandeSteps {
    private FournisseurProduit fournisseurProduit;
    private ServiceCommande serviceCommande;
    private ProfilClient profilClient;
    private RecuCommande recuCommande;
    private CommandeException erreurCommande;

    @Before
    public void initialiser() {
        fournisseurProduit = mock(FournisseurProduit.class);
        serviceCommande = new ServiceCommande(fournisseurProduit);
        profilClient = ProfilClient.STANDARD;
        recuCommande = null;
        erreurCommande = null;
    }

    @Given("a product {string} named {string} costing {bigdecimal} with a stock of {int}")
    public void unProduitExiste(String reference, String nom, BigDecimal prixUnitaire, int stockDisponible) {
        Produit produit = new Produit(reference, nom, prixUnitaire, stockDisponible);
        when(fournisseurProduit.rechercherParReference(reference)).thenReturn(Optional.of(produit));
    }

    @Given("no product exists for reference {string}")
    public void aucunProduitNExiste(String reference) {
        when(fournisseurProduit.rechercherParReference(reference)).thenReturn(Optional.empty());
    }

    @Given("a customer with STANDARD profile")
    public void unClientStandard() {
        profilClient = ProfilClient.STANDARD;
    }

    @Given("a customer with PREMIUM profile")
    public void unClientPremium() {
        profilClient = ProfilClient.PREMIUM;
    }

    @Given("a customer with VIP profile")
    public void unClientVip() {
        profilClient = ProfilClient.VIP;
    }

    @When("the customer orders {int} product(s) with reference {string}")
    public void leClientCommande(int quantite, String referenceProduit) {
        try {
            recuCommande = serviceCommande.passerCommande(
                    new Commande("client@example.com", referenceProduit, quantite),
                    profilClient
            );
        } catch (CommandeException exception) {
            erreurCommande = exception;
        }
    }

    @Then("the order is accepted")
    public void laCommandeEstAcceptee() {
        assertNull(erreurCommande);
        assertNotNull(recuCommande);
    }

    @Then("the receipt contains product {string}, quantity {int}, total {bigdecimal} and message {string}")
    public void leRecuContient(String referenceProduit, int quantite, BigDecimal total, String message) {
        assertEquals(referenceProduit, recuCommande.referenceProduit());
        assertEquals(quantite, recuCommande.quantite());
        assertEquals(0, total.compareTo(recuCommande.montantTotal()));
        assertEquals(message, recuCommande.messageConfirmation());
    }

    @Then("the order is rejected with message {string}")
    public void laCommandeEstRefuseeAvecLeMessage(String message) {
        assertNull(recuCommande);
        assertNotNull(erreurCommande);
        assertEquals(message, erreurCommande.getMessage());
    }
}
