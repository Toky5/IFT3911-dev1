
package naval;

import transport.ITypeSection;

public enum TypeSectionPaquebot implements ITypeSection {

    I, O, S, F, D;

    public int getCapacite() {
        throw new UnsupportedOperationException();
    }

    public char getCode() {
        throw new UnsupportedOperationException();
    }

    public double getCoefficient() {
        throw new UnsupportedOperationException();
    }
}
