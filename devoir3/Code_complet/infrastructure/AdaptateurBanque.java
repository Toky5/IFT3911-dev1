
package infrastructure;

import paiement.IServicePaiement;

public class AdaptateurBanque implements IServicePaiement {

    private ServiceBanqueExterne banque;

    public AdaptateurBanque(ServiceBanqueExterne banque) {
        this.banque = java.util.Objects.requireNonNull(banque);
    }

    @Override
    public String autoriser(
            String numeroCarte,
            String expiration,
            double montant) {

        if (!Double.isFinite(montant) || montant <= 0) {
            throw new IllegalArgumentException("Montant invalide");
        }

        long cents = java.math.BigDecimal.valueOf(montant)
                .movePointRight(2)
                .setScale(0, java.math.RoundingMode.HALF_UP)
                .longValueExact();

        return banque.traiterTransaction(
                numeroCarte,
                expiration,
                cents);
    }
}
