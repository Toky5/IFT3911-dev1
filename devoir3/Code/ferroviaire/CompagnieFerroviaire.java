package ferroviaire;

import transport.Compagnie;

public class CompagnieFerroviaire extends Compagnie {
	public CompagnieFerroviaire() {
	}

	public CompagnieFerroviaire(String code, String nom) {
		super(code, nom);
	}
	private java.util.Vector<Train> trains;
	private java.util.Vector<TrajetFerroviaire> trajets;
}