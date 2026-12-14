package naval;

import commun.DateHeure;

public class Escale {
	private int rang;
	private DateHeure arrivee;
	private DateHeure depart;
	private Port port;

	public Port getPort() {
		return this.port;
	}
}