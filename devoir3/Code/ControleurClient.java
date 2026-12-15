package application;

import java.util.List;
import java.util.Date;
import catalogue.CatalogueVoyages;
import catalogue.CatalogueTerminaux;
import catalogue.RegistreReservations;
import paiement.IServicePaiement;
import commun.ModeTransport;
import commun.Priorite;

public class ControleurClient implements IServiceClient {
	private CatalogueVoyages catalogueVoyages;
	private CatalogueTerminaux catalogueTerminaux;
	private RegistreReservations registre;
	private IServicePaiement servicePaiement;

	public List<String> verifierVoyages(ModeTransport mode, String origine, String destination, Date date, char typeSection) {
		throw new UnsupportedOperationException();
	}

	public String reserver(String numeroVoyage, char typeSection, Priorite p) {
		throw new UnsupportedOperationException();
	}

	public String payer(String numeroReservation, String nom, String courriel, String passeport, String numeroCarte, String expiration) {
		throw new UnsupportedOperationException();
	}
}