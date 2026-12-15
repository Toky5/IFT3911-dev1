package application;

import java.util.Stack;

/**
 * Patron Commande : invocateur.
 * Variante annulation multiple, sans refaire : l'historique est une pile.
 */
public class GestionnaireCommandes {
	private Stack<Commande> historique = new Stack<Commande>();

	public void executer(Commande c) {
		c.executer();
		historique.push(c);
	}

	/** Annule la derniere commande executee. Retourne false s'il n'y a rien a annuler. */
	public boolean annuler() {
		if (historique.isEmpty()) {
			return false;
		}
		Commande c = historique.pop();
		c.annuler();
		return true;
	}

	public int getTailleHistorique() {
		return historique.size();
	}
}
