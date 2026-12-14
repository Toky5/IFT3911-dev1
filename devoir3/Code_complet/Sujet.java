package catalogue;

import java.util.Vector;
import catalogue.Observateur;

public abstract class Sujet {
	public Vector<Observateur> observateurs = new Vector<Observateur>();

	public void attacher(Observateur o) {
		throw new UnsupportedOperationException();
	}

	public void detacher(Observateur o) {
		throw new UnsupportedOperationException();
	}

	protected void notifier() {
		throw new UnsupportedOperationException();
	}
}