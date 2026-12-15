package transport;

public abstract class Terminal {
	private String code;
	private String ville;

	protected Terminal() {
	}

	protected Terminal(String code, String ville) {
		this.code = code;
		this.ville = ville;
	}
	
	public String getCode() {
		return this.code;
	}
}