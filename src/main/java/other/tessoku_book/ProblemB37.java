package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemB37 {

	/** 最大桁数 */
	private static final int N = 15;
	/** 10 */
	private static final int TEN = 10;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			long n = scanner.nextLong();
			long[] power10 = new long[N + 1];
			power10[0] = 1L;
			IntStream.rangeClosed(1, N).forEach(i -> power10[i] = power10[i - 1] * TEN);
			long[][] r = new long[N][TEN];
			IntStream.range(0, N).forEach(i -> {
				long digit = (n / power10[i]) % TEN;
				IntStream.range(0, TEN).forEach(j -> r[i][j] = (n / power10[i + 1]) * power10[i]
						+ ((j < digit) ? power10[i] : 0) + ((j == digit) ? n % power10[i] + 1 : 0));
			});
			System.out.println(IntStream.range(0, N)
					.mapToLong(i -> IntStream.range(0, TEN).mapToLong(j -> j * r[i][j]).sum()).sum());
		}
	}
}
