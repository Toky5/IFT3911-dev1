package presentation;

import application.IServiceClient;
import catalogue.ModeleSysteme;
import transport.CritereRecherche;

public class InterfaceClient {
	private IServiceClient service;
	private ModeleSysteme modele;
	private CritereRecherche critere;

	private void rafraichir() {
		throw new UnsupportedOperationException();
	}

	public void mettreAJour() {
		throw new UnsupportedOperationException();
	}
}