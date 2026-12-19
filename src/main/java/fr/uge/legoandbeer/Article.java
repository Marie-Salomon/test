package fr.uge.legoandbeer;

import java.util.Locale;
import java.util.Objects;

public sealed interface Article permits Beer, Lego {
	public static Article parseArticle(String line) {
		Objects.requireNonNull(line);
		var str = line.split(",", -1);
		if(str.length != 3) {
			throw new IllegalArgumentException(line);
		}
		boolean a;
		try {
            var quantity = Integer.parseInt(str[1]);
            return switch (str[0]) {
                case "lego" -> new Lego(quantity, str[2]);
                case "beer" -> new Beer(quantity, BeerKind.valueOf(str[2].toUpperCase(Locale.ROOT)));
                default -> throw new IllegalArgumentException(line);
            };
        } catch (RuntimeException e) {
            throw new IllegalArgumentException(line, e); 
        }
	}
	
	/*long price();*/
}
