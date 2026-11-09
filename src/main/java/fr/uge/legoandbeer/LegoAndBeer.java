package fr.uge.legoandbeer;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class LegoAndBeer {
	private LegoAndBeer() {

	}

	static List<Article> readArticlesFromFile(Path path) throws IOException {
		try (var r = java.nio.file.Files.lines(path)) {
			return r.filter(a -> !a.isBlank()).map(a -> Article.parseArticle(a)).toList();
		}
	}

	static long price(Article article) {
		Objects.requireNonNull(article);
		return switch (article) {
		case Lego(int quantity, String name) -> (long) quantity * name.length() * 20;
		case Beer(int quantity, BeerKind kind) -> switch (kind) {
		case BLONDE -> (long) quantity;
		default -> (long) quantity * 3;
		};
		};
	}

	static void printReceipt(List<Article> articles) {
	    Objects.requireNonNull(articles);

	    var result = articles.stream().collect(
	        Collectors.teeing(
	            Collectors.summingLong(LegoAndBeer::price),
	            
	            Collectors.flatMapping(
	                article -> switch (article) {
	                    case Lego lego -> Stream.of(lego);
	                    case Beer _    -> null;
	                },
	                Collectors.maxBy(Comparator.comparingInt(lego -> lego.name().length()))
	            ),
	            
	            (sum, maxLegoo) -> {
	                System.out.println("sum: " + sum);
	                maxLegoo.ifPresent(maxLego -> System.out.println("max lego: " + maxLego.name()));
	                return null;
	            }
	        )
	    );
	}
	
	public static void main(String[] args) {
		if (args.length != 1) {
			System.err.println("Usage:");
			System.exit(1);
		}

		var path = Path.of(args[0]);

		try {
			var articles = readArticlesFromFile(path);
			printReceipt(articles);
		} catch (Exception e) {
			System.err.println(e.getMessage());
			System.exit(1);
		}
	}
}

/*
 * var articles=new ArrayList<Article>(); Objects.requireNonNull(path); try (var
 * reader = Files.newBufferedReader(path)) { String line; Article article; while
 * ((line = reader.readLine()) != null) { if(!line.isBlank()) { article =
 * Article.parseArticle(line); articles.add(article); }
 * 
 * } } return Collections.unmodifiableList(articles);
 */