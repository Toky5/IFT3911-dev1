package catalogue;

import java.util.Vector;

/**
 * Patron Observateur : sujet abstrait.
 * Garde la liste des observateurs et les previent quand son etat change.
 */
public abstract class Sujet {
	private Vector<Observateur> observateurs = new Vector<Observateur>();

	public void attacher(Observateur o) {
		if (o != null && !observateurs.contains(o)) {
			observateurs.add(o);
		}
	}

	public void detacher(Observateur o) {
		observateurs.remove(o);
	}

	/** Appelee par le sujet concret a la fin de chaque changement d'etat. */
	protected void notifier() {
		// copie : un observateur peut se detacher pendant la notification
		Vector<Observateur> copie = new Vector<Observateur>(observateurs);
		for (Observateur o : copie) {
			o.mettreAJour();
		}
	}
}
