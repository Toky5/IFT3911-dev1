package catalogue;

import java.util.List;
import transport.Voyage;
import transport.CritereRecherche;

public class CatalogueVoyages implements Repertoire<Voyage> {
	private java.util.Vector<Voyage> voyages;

	public List<Voyage> rechercher(CritereRecherche c) {
		throw new UnsupportedOperationException();
	}

	public void ajouter(Voyage voyage) {
		throw new UnsupportedOperationException();
	}

	public void retirer(String id) {
		throw new UnsupportedOperationException();
	}

	public Voyage trouver(String id) {
		throw new UnsupportedOperationException();
	}
}