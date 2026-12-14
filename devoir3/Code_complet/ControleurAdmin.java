package application;

import java.util.Map;
import commun.ModeTransport;
import transport.FabriqueTransport;
import catalogue.ModeleSysteme;

public class ControleurAdmin implements IServiceAdmin {
	private Map<ModeTransport, FabriqueTransport> fabriques;
	private ModeleSysteme modele;
	public GestionnaireCommandes unnamed_GestionnaireCommandes_;

	public void ajouterVoyage() {
		throw new UnsupportedOperationException();
	}

	public void annuler() {
		throw new UnsupportedOperationException();
	}

	public void modifierPrix() {
		throw new UnsupportedOperationException();
	}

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