package naval;

import transport.Compagnie;
import transport.Vehicule;

public class Paquebot extends Vehicule {

    public Paquebot() {
    }

    public Paquebot(CompagnieCroisiere compagnie, String id) {
        super(compagnie, id);
    }

    @Override
    public Compagnie getCompagnie() {
        return super.getCompagnie();
    }
}
