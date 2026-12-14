package application;

import java.util.List;
import java.util.Date;
import commun.ModeTransport;
import commun.Priorite;

public interface IServiceClient {

	public List<String> verifierVoyages(ModeTransport mode, String origine, String destination, Date date, char typeSection);

	public String reserver(String numeroVoyage, char typeSection, Priorite p);

	public String payer(String numeroReservation, String nom, String courriel, String passeport, String numeroCarte, String expiration);
}