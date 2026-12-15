package transport;

public abstract class Compagnie {
	private String code;
	private String nom;
	private double pleinTarif;

	protected Compagnie() {
	}

	protected Compagnie(String code, String nom) {
		this.code = code;
		this.nom = nom;
	}

	public double getPrix(ITypeSection t) {
		throw new UnsupportedOperationException();
	}

	public String getNom() {
		return this.nom;
	}

	public String getCode() {
		return this.code;
	}
}