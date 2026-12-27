package abc.abc201_250.abc250;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemD {

	/** 最大値 */
	private static final int N = 1_000_000;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			Long[] primes = calcPrimes(N);
			long n = scanner.nextLong();
			long answer = 0L;
			for (int i = 1; i < primes.length; i++) {
				long q3 = primes[i] * primes[i] * primes[i];
				if (q3 > n) {
					break;
				}
				int lb = ~Arrays.binarySearch(primes, n / q3, (x, y) -> (x.compareTo(y) > 0) ? 1 : -1);
				answer += Math.min(i, lb);
			}
			System.out.println(answer);
		}
	}

	/**
	 * n以下の素数の一覧を計算する
	 *
	 * @param n
	 * @return n以下の素数の一覧
	 */
	private static Long[] calcPrimes(int n) {
		boolean[] isPrime = new boolean[n + 1];
		Arrays.fill(isPrime, true);
		isPrime[0] = isPrime[1] = false;
		IntStream.rangeClosed(2, n).filter(i -> isPrime[i]).forEach(i -> {
			for (int j = i + i; j <= n; j += i) {
				isPrime[j] = false;
			}
		});
		return IntStream.rangeClosed(2, n).filter(i -> isPrime[i]).asLongStream().boxed().toArray(Long[]::new);
	}
}
