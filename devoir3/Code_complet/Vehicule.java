package transport;

import java.util.List;

public abstract class Vehicule {
	private String identifiant;
	private java.util.Vector<Section> sections;

	public Section getSection(ITypeSection t) {
		throw new UnsupportedOperationException();
	}

	public abstract Compagnie getCompagnie();

	public List<Section> getSections() {
		throw new UnsupportedOperationException();
	}
}