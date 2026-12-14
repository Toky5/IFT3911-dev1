package catalogue;

public interface Repertoire<T> {

	public void ajouter(T e);

	public void retirer(String id);

	public T trouver(String id);
}