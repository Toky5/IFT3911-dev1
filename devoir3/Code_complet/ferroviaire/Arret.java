package ferroviaire;

import commun.DateHeure;

public class Arret {
	private int rang;
	private DateHeure heurePassage;
	private Gare gare;

	public Gare getGare() {
		return this.gare;
	}
}