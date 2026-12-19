package fr.uge.legoandbeer;

import java.util.Objects;

public record Beer(int quantity, BeerKind kind) implements Article {
	public Beer {
		Objects.requireNonNull(kind);

		if (quantity <= 0) {
			throw new IllegalArgumentException("Quantity can not be <=0");
		}

	}
	/*je sais pas*/
	/*public long price() {
		return switch (kind) {
		case BLONDE -> (long)quantity;
		default -> (long) quantity * 3;
		};
	}*/
}
