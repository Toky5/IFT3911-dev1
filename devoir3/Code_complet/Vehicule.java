package transport;

import java.util.List;

public abstract class Vehicule {
	private String identifiant;
	private java.util.Vector<Section> sections = new java.util.Vector<>();

	private Compagnie compagnie;

	protected Vehicule() {
	}
	protected Vehicule(Compagnie compagnie, String identifiant) {
		this.compagnie = compagnie;
		this.identifiant = identifiant;
	}

	public Section getSection(ITypeSection t) {
		java.util.Objects.requireNonNull(t);

		for (Section section : sections) {
			if (t.equals(section.getType())) {
				return section;
			}
		}

		throw new java.util.NoSuchElementException("Section absente du vehicule");
	}

	public void ajouterSection(Section section) {
		java.util.Objects.requireNonNull(section);
		ITypeSection type = java.util.Objects.requireNonNull(section.getType());

		for (Section existante : sections) {
			if (type.equals(existante.getType())) {
				throw new IllegalArgumentException("Type de section deja present");
			}
		}

		sections.add(section);
	}

	public Compagnie getCompagnie() {
		return this.compagnie;
	}

	public List<Section> getSections() {
		return java.util.Collections.unmodifiableList(sections);
	}
}