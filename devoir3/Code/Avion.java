package aerien;

import transport.Compagnie;
import transport.Vehicule;

public class Avion extends Vehicule {

	public Avion() {
	}

	public Avion(CompagnieAerienne compagnie, String id) {
		super(compagnie, id);
	}

	public Compagnie getCompagnie() {
		return super.getCompagnie();
	}
}