package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA33 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			System.out.println(
					(0 == IntStream.range(0, n).reduce(0, (s, i) -> s ^ scanner.nextInt())) ? "Second" : "First");
		}
	}
}
