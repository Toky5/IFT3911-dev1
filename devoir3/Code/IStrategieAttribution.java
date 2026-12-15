package transport;

import java.util.List;
import commun.Priorite;

public interface IStrategieAttribution {

	public UniteReservable choisir(List<UniteReservable> libres, Priorite p);
}