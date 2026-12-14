package transport;

public abstract class Compagnie {
	private String code;
	private String nom;
	private double pleinTarif;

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