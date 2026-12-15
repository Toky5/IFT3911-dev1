package application;

/** Patron Commande : operation de l'administrateur, executable et annulable. */
public interface Commande {

	public void executer();

	public void annuler();
}
