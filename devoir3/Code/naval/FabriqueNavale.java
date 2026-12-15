package naval;

import transport.Voyage;
import transport.Vehicule;
import transport.Compagnie;
import transport.Terminal;
import transport.FabriqueTransport;

public class FabriqueNavale implements FabriqueTransport {

	private static final FabriqueNavale instance = new FabriqueNavale();

	private FabriqueNavale() {
	}

	public static FabriqueNavale getInstance() {
		return instance;
	}

	public Voyage creerVoyage(Vehicule v, String numero, String depart, String arrivee) {
		if (!(v instanceof Paquebot)) {
			throw new IllegalArgumentException("Vehicule incompatible");
		}
		return new Croisiere((Paquebot) v, numero, depart, arrivee);
	}

	public Compagnie creerCompagnie(String code, String nom) {
		return new CompagnieCroisiere(code, nom);
	}

	public Vehicule creerVehicule(Compagnie c, String id) {
		if (!(c instanceof CompagnieCroisiere)) {
			throw new IllegalArgumentException("Compagnie incompatible");
		}
		return new Paquebot((CompagnieCroisiere) c, id);
	}

	public Terminal creerTerminal(String code, String ville) {
		return new Port(code, ville);
	}
}