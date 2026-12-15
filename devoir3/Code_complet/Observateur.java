package catalogue;

/**
 * Patron Observateur : interface des observateurs du modele.
 * Variante pull : mettreAJour() ne transporte aucune donnee ;
 * l'observateur relit l'etat du sujet lui-meme.
 */
public interface Observateur {

	public void mettreAJour();
}
