package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA40 {

	/** Aの最大値 */
	private static final int N = 100;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long[] count = new long[N + 1];
			Arrays.fill(count, 0);
			IntStream.range(0, n).forEach(i -> count[scanner.nextInt()]++);
			System.out.println(
					IntStream.rangeClosed(1, N).mapToLong(i -> count[i] * (count[i] - 1) * (count[i] - 2) / 6).sum());
		}
	}
}
