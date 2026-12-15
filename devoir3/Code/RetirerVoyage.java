package application;

import transport.Voyage;
import catalogue.ModeleSysteme;

public class RetirerVoyage implements Commande {
	private String id;
	private Voyage retire;
	private ModeleSysteme modele;

	public RetirerVoyage(ModeleSysteme modele, String id) {
		this.modele = modele;
		this.id = id;
	}

	public void executer() {
		// on garde le voyage retire pour pouvoir le remettre
		retire = modele.retirerVoyage(id);
	}

	public void annuler() {
		if (retire != null) {
			modele.ajouterVoyage(retire);
		}
	}
}
