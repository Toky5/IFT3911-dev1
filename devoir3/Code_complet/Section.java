package transport;

import java.util.List;

public abstract class Section {
	private ITypeSection type;
	private java.util.Vector<UniteReservable> unites;

	public List<UniteReservable> getUnites() {
		throw new UnsupportedOperationException();
	}

	public ITypeSection getType() {
		return this.type;
	}
}