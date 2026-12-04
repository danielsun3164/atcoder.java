package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB40 {

	/** 100 */
	private static final int HUNDRED = 100;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long[] count = new long[HUNDRED];
			Arrays.fill(count, 0L);
			IntStream.range(0, n).forEach(i -> count[scanner.nextInt() % HUNDRED]++);
			System.out.println(IntStream.rangeClosed(0, HUNDRED >> 1)
					.mapToLong(i -> ((0 == i) || (i == HUNDRED - i)) ? count[i] * (count[i] - 1) / 2
							: count[i] * count[HUNDRED - i])
					.sum());
		}
	}
}
