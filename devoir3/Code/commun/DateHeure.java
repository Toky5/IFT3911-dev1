package commun;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public final class DateHeure {

    private final LocalDateTime valeur;

    public DateHeure(LocalDateTime valeur) {
        this.valeur = Objects.requireNonNull(valeur);
    }

    public LocalDateTime getValeur() {
        return valeur;
    }

    public String formater(String motif) {
        return valeur.format(
                DateTimeFormatter.ofPattern(motif));
    }

    @Override
    public String toString() {
        return valeur.toString();
    }
}
