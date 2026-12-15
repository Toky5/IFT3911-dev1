package application;

public interface IServiceAdmin {

	public void creerCompagnie(String mode, String code, String nom);

	public void creerTerminal(String mode, String code, String ville);

	public void creerVehicule(String mode, String codeCompagnie, String id);

	public void creerVoyage(String mode, String idVehicule, String numero, String depart, String arrivee);

	public void assignerPrix(String codeCompagnie, double pleinTarif);
}