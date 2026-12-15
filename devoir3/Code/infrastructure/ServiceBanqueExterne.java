
package infrastructure;

public class ServiceBanqueExterne {

    public String traiterTransaction(
            String numeroCarte,
            String expiration,
            long montantCents) {

        // Simulation locale d'un service bancaire externe.

        if (numeroCarte == null
                || numeroCarte.trim().isEmpty()
                || expiration == null
                || expiration.trim().isEmpty()
                || montantCents <= 0) {

            throw new IllegalArgumentException(
                    "Données de paiement invalides");
        }

        return "SIM-" + java.util.UUID.randomUUID();
    }
}
