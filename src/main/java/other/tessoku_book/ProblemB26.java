package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB26 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			boolean[] primes = calcPrimes(n);
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			IntStream.rangeClosed(2, n).filter(i -> primes[i])
					.forEach(i -> sb.append(i).append(System.lineSeparator()));
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	/**
	 * 最大値まで素数かどうかの配列を計算する
	 *
	 * @return 最大値まで素数かどうかの配列
	 */
	private static boolean[] calcPrimes(int n) {
		boolean[] primes = new boolean[n + 1];
		Arrays.fill(primes, true);
		primes[0] = primes[1] = false;
		IntStream.rangeClosed(2, n).filter(i -> primes[i]).forEach(i -> {
			for (int j = i + i; j <= n; j += i) {
				primes[j] = false;
			}
		});
		return primes;
	}
}
