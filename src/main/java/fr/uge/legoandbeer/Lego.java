package fr.uge.legoandbeer;

import java.util.Objects;

public record Lego(int quantity, String name)  implements Article{
	public Lego{
		Objects.requireNonNull(name);
		if(quantity<=0) {
			throw new IllegalArgumentException("Quantity can not be <=0");
		}
	}
	
	/*public long price() {
		return (long) 20*quantity*(name.length());
	}*/
}
