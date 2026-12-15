package catalogue;

import transport.Compagnie;

public class CatalogueCompagnies implements Repertoire<Compagnie> {
	private java.util.Vector<Compagnie> compagnies;

	public void ajouter(Compagnie compagnie) {
		throw new UnsupportedOperationException();
	}

	public void retirer(String id) {
		throw new UnsupportedOperationException();
	}

	public Compagnie trouver(String id) {
		throw new UnsupportedOperationException();
	}
}