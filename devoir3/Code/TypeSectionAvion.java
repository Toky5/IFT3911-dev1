
package aerien;

import transport.ITypeSection;

public enum TypeSectionAvion implements ITypeSection {

    F, A, P, E;

    public char getCode() {
        throw new UnsupportedOperationException();
    }

    public double getCoefficient() {
        throw new UnsupportedOperationException();
    }
}
