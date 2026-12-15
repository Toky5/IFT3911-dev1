package application;

import catalogue.ModeleSysteme;

public class ModifierPrix implements Commande {
	private String id;
	private String section;
	private double nouveauPrix;
	private double ancienPrix;
	private ModeleSysteme modele;

	public ModifierPrix(ModeleSysteme modele, String id, String section, double nouveauPrix) {
		this.modele = modele;
		this.id = id;
		this.section = section;
		this.nouveauPrix = nouveauPrix;
	}

	public void executer() {
		// on garde l'ancien prix pour pouvoir le remettre
		ancienPrix = modele.modifierPrix(id, section, nouveauPrix);
	}

	public void annuler() {
		modele.modifierPrix(id, section, ancienPrix);
	}
}
