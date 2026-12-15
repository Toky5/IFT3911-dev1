package commun;

import java.util.Set;

public enum Disposition {

    S, C, M, L;

    public int getNbColonnes() {
        throw new UnsupportedOperationException();
    }

    public Set<Integer> getAiles() {
        throw new UnsupportedOperationException();
    }
}
