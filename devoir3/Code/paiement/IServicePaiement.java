package paiement;

public interface IServicePaiement {

	public String autoriser(String numeroCarte, String expiration, double montant);
}