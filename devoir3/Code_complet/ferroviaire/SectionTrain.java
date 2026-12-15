package ferroviaire;

import commun.Disposition;
import transport.Section;

public class SectionTrain extends Section {
	private Disposition disposition;

	public SectionTrain() {
	}

	public SectionTrain(TypeSectionTrain type) {
		super(type);
	}
	
	public Disposition getDisposition() {
		return this.disposition;
	}
}