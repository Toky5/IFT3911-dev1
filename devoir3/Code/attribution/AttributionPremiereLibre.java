package attribution;

import java.util.List;
import transport.UniteReservable;
import commun.Priorite;
import transport.IStrategieAttribution;

public class AttributionPremiereLibre implements IStrategieAttribution {

	public UniteReservable choisir(List<UniteReservable> libres, Priorite p) {
		java.util.Objects.requireNonNull(
			libres, "La liste des unites est obligatoire"
		);

		if (libres.isEmpty()) {
			throw new java.util.NoSuchElementException("Aucune unite disponible");
		}

		return libres.get(0);
	}
}