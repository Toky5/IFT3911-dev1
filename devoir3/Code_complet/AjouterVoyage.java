package application;

import transport.Voyage;
import catalogue.ModeleSysteme;

public class AjouterVoyage implements Commande {
	private Voyage voyage;
	private ModeleSysteme modele;

	public AjouterVoyage(ModeleSysteme modele, Voyage voyage) {
		this.modele = modele;
		this.voyage = voyage;
	}

	public void executer() {
		modele.ajouterVoyage(voyage);
	}

	public void annuler() {
		modele.retirerVoyage(voyage.getNumero());
	}
}
