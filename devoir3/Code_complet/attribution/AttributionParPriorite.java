package attribution;

import java.util.List;
import transport.UniteReservable;
import commun.Priorite;
import transport.IStrategieAttribution;

public class AttributionParPriorite implements IStrategieAttribution {

	public UniteReservable choisir(List<UniteReservable> libres, Priorite p) {
		java.util.Objects.requireNonNull(
			libres, "La liste des unites est obligatoire"
		);
		java.util.Objects.requireNonNull(
			p, "La priorite est obligatoire"
		);

		if (libres.isEmpty()) {
			throw new java.util.NoSuchElementException("Aucune unite disponible");
		}

		for (UniteReservable unite : libres) {
			if (unite instanceof transport.Siege) {
				transport.Siege siege = (transport.Siege) unite;

				if ((p == Priorite.FENETRE && siege.estFenetre())
						|| (p == Priorite.ALLEE && siege.estAllee())) {
					return siege;
				}
			}
		}

		return libres.get(0);
	}
}