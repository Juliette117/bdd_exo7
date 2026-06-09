package org.example.commande;

import java.math.BigDecimal;

public enum ProfilClient {
    STANDARD(BigDecimal.ZERO),
    PREMIUM(new BigDecimal("0.10")),
    VIP(new BigDecimal("0.20"));

    private final BigDecimal tauxRemise;

    ProfilClient(BigDecimal tauxRemise) {
        this.tauxRemise = tauxRemise;
    }

    public BigDecimal tauxRemise() {
        return tauxRemise;
    }
}
