package other.tessoku_book;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemC13 {

	/** mod対象数字 */
	private static final long MOD = 1_000_000_007L;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long p = scanner.nextLong();
			Map<Long, Long> map = new HashMap<>();
			IntStream.range(0, n).forEach(_ -> {
				long a = scanner.nextLong() % MOD;
				map.put(a, map.getOrDefault(a, 0L) + 1);
			});
			Map<Long, Boolean> unused = new HashMap<>();
			map.keySet().forEach(ai -> unused.put(ai, true));
			System.out.println(map.keySet().stream().filter(ai -> unused.get(ai)).mapToLong(ai -> {
				long b = p * powMod(ai, MOD - 2) % MOD;
				if (b == ai) {
					long value = map.get(ai);
					return value * (value - 1) / 2;
				} else {
					if ((b != 0) && (ai != 0)) {
						unused.put(b, false);
						unused.put(ai, false);
					}
					return map.get(ai) * map.getOrDefault(b, 0L);
				}
			}).sum());
		}
	}

	/**
	 * n^m mod MODを計算する
	 *
	 * @param n
	 * @param m
	 * @return n^m mod MOD
	 */
	private static long powMod(long n, long m) {
		long result = 1L;
		while (m > 0) {
			if (1L == (1L & m)) {
				result = result * n % MOD;
			}
			n = n * n % MOD;
			m >>= 1;
		}
		return result;
	}
}
