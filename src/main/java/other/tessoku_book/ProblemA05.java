package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA05 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			System.out.println(IntStream.rangeClosed(Math.max(1, k - 2 * n), Math.min(n, k - 2))
					.map(i -> ((k - i) > n + 1) ? (2 * n + 1 - k + i) : (k - i - 1)).sum());
		}
	}
}
