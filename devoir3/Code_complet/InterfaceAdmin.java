package presentation;

import application.IServiceAdmin;
import catalogue.ModeleSysteme;
import catalogue.Observateur;
import transport.Voyage;

/** Observateur concret : affiche tous les voyages du modele. */
public class InterfaceAdmin implements Observateur {
	private IServiceAdmin service;
	private ModeleSysteme modele;

	public InterfaceAdmin(IServiceAdmin service, ModeleSysteme modele) {
		this.service = service;
		this.modele = modele;
		modele.attacher(this);
	}

	public void mettreAJour() {
		// variante pull : on relit l'etat du modele
		rafraichir();
	}

	private void rafraichir() {
		System.out.println("[Admin] " + modele.getVoyages().size() + " voyage(s) :");
		for (Voyage v : modele.getVoyages()) {
			System.out.println("[Admin]   " + v.getNumero());
		}
	}
}
