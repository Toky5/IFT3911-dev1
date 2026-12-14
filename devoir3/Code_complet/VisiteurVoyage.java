package transport;

import aerien.Vol;
import ferroviaire.TrajetFerroviaire;
import naval.Croisiere;

public interface VisiteurVoyage {

	public String visiter(Vol v);

	public String visiter(TrajetFerroviaire t);

	public String visiter(Croisiere c);
}