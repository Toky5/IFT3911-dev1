package reservation;

import commun.DateHeure;
import paiement.Paiement;

public class Reservation {
	private String numero;
	private DateHeure dateHeureCreation;
	private EtatReservation etat;
	private IOffre offre;
	private IReservable unite;
	private Passager passager;
	private Paiement paiement;

public Reservation() {
	}

	public Reservation(IOffre offre, IReservable unite) {
		this.offre = java.util.Objects.requireNonNull(offre);
		this.unite = java.util.Objects.requireNonNull(unite);
		this.numero = java.util.UUID.randomUUID().toString();
		this.dateHeureCreation = new DateHeure(java.time.LocalDateTime.now());
		this.etat = EtatReservation.EN_ATTENTE;
	}

	public String getNumero() {
		return this.numero;
	}

	public IReservable getUnite() {
		return this.unite;
	}

public boolean estActive(DateHeure maintenant) {
    java.util.Objects.requireNonNull(maintenant);

    if (etat == EtatReservation.CONFIRMEE) {
        return true;
    }

    return etat == EtatReservation.EN_ATTENTE
        && dateHeureCreation != null
        && maintenant.getValeur().isBefore(
            dateHeureCreation.getValeur().plusHours(24));
	}

	public double getMontant() {
		throw new UnsupportedOperationException();
	}

	public void confirmer(Passager p, Paiement pa) {
		throw new UnsupportedOperationException();
	}
}