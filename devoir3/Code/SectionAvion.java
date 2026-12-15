package aerien;

import commun.Disposition;
import transport.Section;

public class SectionAvion extends Section {
	private Disposition disposition;

	public SectionAvion() {
	}

	public SectionAvion(TypeSectionAvion type) {
		super(type);
	}

	public Disposition getDisposition() {
		return this.disposition;
	}
}