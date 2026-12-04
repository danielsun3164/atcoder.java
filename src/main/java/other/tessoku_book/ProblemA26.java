package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA26 {

	/** 最大値 */
	private static final int MAX = 300_000;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			boolean[] primes = calcPrimes();
			int q = scanner.nextInt();
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				int x = scanner.nextInt();
				sb.append(primes[x] ? "Yes" : "No").append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	/**
	 * 最大値まで素数かどうかの配列を計算する
	 *
	 * @return 最大値まで素数かどうかの配列
	 */
	private static boolean[] calcPrimes() {
		boolean[] primes = new boolean[MAX + 1];
		Arrays.fill(primes, true);
		primes[0] = primes[1] = false;
		IntStream.rangeClosed(2, MAX).filter(i -> primes[i]).forEach(i -> {
			for (int j = i + i; j <= MAX; j += i) {
				primes[j] = false;
			}
		});
		return primes;
	}
}
