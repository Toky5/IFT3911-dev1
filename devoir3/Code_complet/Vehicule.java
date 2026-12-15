package transport;

import java.util.List;

public abstract class Vehicule {
	private String identifiant;
	private java.util.Vector<Section> sections;

	private Compagnie compagnie;

	protected Vehicule() {
	}
	protected Vehicule(Compagnie compagnie, String identifiant) {
		this.compagnie = compagnie;
		this.identifiant = identifiant;
	}

	public Section getSection(ITypeSection t) {
		throw new UnsupportedOperationException();
	}

	public Compagnie getCompagnie() {
		return this.compagnie;
	}

	public List<Section> getSections() {
		throw new UnsupportedOperationException();
	}
}