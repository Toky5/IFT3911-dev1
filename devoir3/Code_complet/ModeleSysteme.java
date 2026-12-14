package catalogue;

import transport.Voyage;
import java.util.List;

public class ModeleSysteme extends Sujet {
	private CatalogueVoyages voyages;
	private CatalogueTerminaux terminaux;
	private CatalogueCompagnies compagnies;
	private RegistreReservations registre;

	public void ajouterVoyage(Voyage v) {
		throw new UnsupportedOperationException();
	}

	public void retirerVoyage(String id) {
		throw new UnsupportedOperationException();
	}

	public void modifierPrix(Object id, Object section, Object prix) {
		throw new UnsupportedOperationException();
	}

	public void reserver(Object idVoyage, Object idSiege) {
		throw new UnsupportedOperationException();
	}

	public List<Voyage> getVoyages() {
		throw new UnsupportedOperationException();
	}

	public List<Voyage> rechercher(Object c) {
		throw new UnsupportedOperationException();
	}

	public double getPrix(Object id, Object section) {
		throw new UnsupportedOperationException();
	}
}