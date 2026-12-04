package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA43 {

	/** 西を表す文字 */
	private static final String WEST = "W";

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), l = scanner.nextInt();
			System.out.println(IntStream.range(0, n).map(i -> {
				int a = scanner.nextInt();
				String b = scanner.next();
				return WEST.equals(b) ? a : l - a;
			}).max().getAsInt());
		}
	}
}
