package ferroviaire;

import transport.Compagnie;
import transport.Vehicule;

public class Train extends Vehicule {

	public Train() {
	}

	public Train(CompagnieFerroviaire compagnie, String id) {
		super(compagnie, id);
	}

	public Compagnie getCompagnie() {
		return super.getCompagnie();
	}
}