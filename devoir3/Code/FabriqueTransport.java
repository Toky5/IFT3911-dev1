package transport;

public interface FabriqueTransport {

	public Compagnie creerCompagnie(String code, String nom);

	public Vehicule creerVehicule(Compagnie c, String id);

	public Voyage creerVoyage(Vehicule v, String numero, String depart, String arrivee);

	public Terminal creerTerminal(String code, String ville);
}