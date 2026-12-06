package abc.abc201_250.abc249;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemD {

	/** A_iの最大値 */
	private static final int N = 200_000;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long[] count = new long[N + 1];
			Arrays.fill(count, 0L);
			IntStream.range(0, n).forEach(i -> count[scanner.nextInt()]++);
			long one = count[1];
			System.out.println(IntStream.rangeClosed(2, N).asLongStream().reduce(one * one * one, (sum, j) -> {
				int intj = (int) j;
				sum += count[intj] * count[intj] * one * 2L;
				for (int i = intj + intj; i <= N; i += intj) {
					sum += count[intj] * count[i] * count[i / intj];
				}
				return sum;
			}));
		}
	}
}
