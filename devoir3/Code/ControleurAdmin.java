package application;

import java.util.HashMap;
import java.util.Map;
import commun.ModeTransport;
import transport.FabriqueTransport;
import transport.Voyage;
import catalogue.ModeleSysteme;

/**
 * Patron Commande : client. Cree les commandes de l'administrateur
 * et les confie a l'invocateur GestionnaireCommandes.
 */
public class ControleurAdmin implements IServiceAdmin {
	private Map<ModeTransport, FabriqueTransport> fabriques = new HashMap<ModeTransport, FabriqueTransport>();
	private ModeleSysteme modele;
	private GestionnaireCommandes gestionnaire = new GestionnaireCommandes();

	public ControleurAdmin(ModeleSysteme modele) {
		this.modele = modele;
	}

	public void ajouterVoyage(Voyage v) {
		gestionnaire.executer(new AjouterVoyage(modele, v));
	}

	public void retirerVoyage(String numero) {
		gestionnaire.executer(new RetirerVoyage(modele, numero));
	}

	public void modifierPrix(String numero, String section, double prix) {
		gestionnaire.executer(new ModifierPrix(modele, numero, section, prix));
	}

	/** Annule la derniere operation de l'administrateur. */
	public boolean annuler() {
		return gestionnaire.annuler();
	}

	// Operations de creation : passent par les fabriques (patron Fabrique, autre membre).

	public void creerCompagnie(String mode, String code, String nom) {
		throw new UnsupportedOperationException();
	}

	public void creerTerminal(String mode, String code, String ville) {
		throw new UnsupportedOperationException();
	}

	public void creerVehicule(String mode, String codeCompagnie, String id) {
		throw new UnsupportedOperationException();
	}

	public void creerVoyage(String mode, String idVehicule, String numero, String depart, String arrivee) {
		throw new UnsupportedOperationException();
	}

	public void assignerPrix(String codeCompagnie, double pleinTarif) {
		throw new UnsupportedOperationException();
	}
}
