package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB33 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			@SuppressWarnings("unused")
			int n = scanner.nextInt(), h = scanner.nextInt(), w = scanner.nextInt();
			System.out.println((0 == IntStream.range(0, n).reduce(0,
					(s, i) -> s ^ (scanner.nextInt() - 1) ^ (scanner.nextInt() - 1))) ? "Second" : "First");
		}
	}
}
