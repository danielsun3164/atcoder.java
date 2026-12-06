package abc.abc201_250.abc249;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc249/editorial/11472 の実装<br/>
 * https://atcoder.jp/contests/abc249/submissions/60264400 にも参考
 */
public class ProblemEx別回答 {

	/** mod対象数字 */
	private static final long MOD = 998_244_353L;
	/** 最大値 */
	private static final int N = 200_000;
	/** 階乗、逆階乗、逆値の配列 */
	private static long[] fact, invFact, inv;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			init();
			int n = scanner.nextInt();
			int[] freq = new int[n];
			IntStream.range(0, n).forEach(_ -> freq[scanner.nextInt() - 1]++);

			long[] pinv2 = new long[n + 1];
			pinv2[0] = 1;
			pinv2[1] = powMod(2, MOD - 2);
			IntStream.rangeClosed(2, n).forEach(i -> pinv2[i] = pinv2[i - 1] * pinv2[1] % MOD);

			long[] f = new long[n + 1];
			IntStream.rangeClosed(0, n).forEach(i -> {
				f[i] = (i > 0) ? f[i - 1] * inv[n] % MOD * pinv2[n - i + 1] % MOD : 1;
				if (i != n) {
					f[i] = f[i] * powMod(MOD + 1 - pinv2[n - i], MOD - 2) % MOD;
				}
			});
			IntStream.rangeClosed(0, n).forEach(i -> f[i] = f[i] * fact[i] % MOD);
			long a = IntStream.range(0, n).mapToLong(i -> f[i] * binom(n, i) % MOD).sum() % MOD,
					b = IntStream.range(0, n)
							.mapToLong(i -> IntStream.range(0, freq[i])
									.mapToLong(j -> binom(freq[i], j) * f[n - freq[i] + j] % MOD).sum() % MOD)
							.sum() % MOD,
					c = n * f[n] % MOD;
			System.out.println((a + MOD - b) % MOD * powMod(c, MOD - 2) % MOD);
		}
	}

	/**
	 * 階乗と逆階乗の配列を初期化
	 */
	private static void init() {
		fact = new long[N + 1];
		invFact = new long[N + 1];
		inv = new long[N + 1];
		fact[0] = 1;
		IntStream.range(0, N).forEach(i -> fact[i + 1] = fact[i] * (i + 1) % MOD);
		invFact[N] = powMod(fact[N], MOD - 2);
		IntStream.iterate(N - 1, i -> i >= 0, i -> i - 1).forEach(i -> invFact[i] = invFact[i + 1] * (i + 1) % MOD);
		inv[1] = 1;
		IntStream.rangeClosed(2, N).forEach(i -> inv[i] = fact[i - 1] * invFact[i] % MOD);
	}

	/**
	 * n_C_k mod MODを計算する
	 *
	 * @param n
	 * @param k
	 * @return n_C_k mod MOD
	 */
	private static long binom(int n, int k) {
		return ((n < k) || (n < 0) || (k < 0)) ? 0L : fact[n] * invFact[k] % MOD * invFact[n - k] % MOD;
	}

	/**
	 * x^a mod MODを計算する
	 *
	 * @param x
	 * @param a
	 * @return x^a mod MOD
	 */
	private static long powMod(long x, long a) {
		long result = 1L;
		x %= MOD;
		while (a > 0) {
			if (1 == (1 & a)) {
				result = result * x % MOD;
			}
			x = x * x % MOD;
			a >>= 1;
		}
		return result;
	}
}
