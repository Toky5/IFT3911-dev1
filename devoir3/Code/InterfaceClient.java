package presentation;

import java.util.List;
import application.IServiceClient;
import catalogue.ModeleSysteme;
import catalogue.Observateur;
import transport.CritereRecherche;
import transport.Voyage;

/** Observateur concret : affiche les voyages qui correspondent au critere du client. */
public class InterfaceClient implements Observateur {
	private IServiceClient service;
	private ModeleSysteme modele;
	private CritereRecherche critere;

	public InterfaceClient(IServiceClient service, ModeleSysteme modele) {
		this.service = service;
		this.modele = modele;
		modele.attacher(this);
	}

	public void setCritere(CritereRecherche critere) {
		this.critere = critere;
	}

	private void rafraichir() {
		List<Voyage> liste;
		if (critere == null) {
			liste = modele.getVoyages();
		} else {
			liste = modele.rechercher(critere);
		}
		System.out.println("[Client] " + liste.size() + " voyage(s) disponible(s)");
	}

	public void mettreAJour() {
		// variante pull : on relit l'etat du modele
		rafraichir();
	}
}
