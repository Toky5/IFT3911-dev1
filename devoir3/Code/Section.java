package transport;

import java.util.List;

public abstract class Section {
	private ITypeSection type;
	private java.util.Vector<UniteReservable> unites = new java.util.Vector<>();

	protected Section() {
	}

	protected Section(ITypeSection type) {
		this.type = java.util.Objects.requireNonNull(type);
	}

	public void ajouterUnite(UniteReservable unite) {
		java.util.Objects.requireNonNull(unite);

		if (unites.contains(unite)) {
			throw new IllegalArgumentException("Unite deja presente");
		}

		unites.add(unite);
	}

	public List<UniteReservable> getUnites() {
		return java.util.Collections.unmodifiableList(unites);
	}

	public ITypeSection getType() {
		return this.type;
	}
}