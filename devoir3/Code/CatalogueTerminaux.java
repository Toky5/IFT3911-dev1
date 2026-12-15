package catalogue;

import transport.Terminal;

public class CatalogueTerminaux implements Repertoire<Terminal> {
	private java.util.Vector<Terminal> terminaux;

	public void ajouter(Terminal terminal) {
		throw new UnsupportedOperationException();
	}

	public void retirer(String id) {
		throw new UnsupportedOperationException();
	}

	public Terminal trouver(String id) {
		throw new UnsupportedOperationException();
	}
}