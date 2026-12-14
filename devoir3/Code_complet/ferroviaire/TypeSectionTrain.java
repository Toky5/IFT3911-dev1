
package ferroviaire;

import transport.ITypeSection;

public enum TypeSectionTrain implements ITypeSection {

    P, E;

    public char getCode() {
        throw new UnsupportedOperationException();
    }

    public double getCoefficient() {
        throw new UnsupportedOperationException();
    }
}
