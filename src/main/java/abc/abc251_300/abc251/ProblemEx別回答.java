package abc.abc251_300.abc251;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 *
 * https://atcoder.jp/contests/abc251/editorial/3954 の解法2：リュカの定理を利用する実装<br/>
 * https://atcoder.jp/contests/abc251/submissions/31644007 にも参考
 */
public class ProblemEx別回答 {

	/** mod対象数字 */
	private static final int MOD = 7;
	/** 階乗、逆階乗の配列 */
	private static int[] fact, invFact;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			init();
			int n = scanner.nextInt(), m = scanner.nextInt(), k = scanner.nextInt();
			Data[] ac = IntStream.range(0, m).mapToObj(_ -> new Data(scanner.nextInt(), scanner.nextInt()))
					.toArray(Data[]::new);
			IntStream.range(1, m).forEach(i -> {
				ac[i - 1].a = (ac[i - 1].a + MOD - ac[i].a) % MOD;
				ac[i].c += ac[i - 1].c;
			});
			int[] b = new int[k + 1];
			Arrays.stream(ac).forEach(data -> {
				int upper = Math.min(n - k, data.c - 1);
				int bin = binomAcc(n - k, upper + 1)[0];
				int lower = Math.max(0, upper - k);
				int[] diff = binomEnum(n - k, lower, upper);
				int diffIndex = diff.length - 1;
				for (int s = 1; s <= k; s++) {
					int curUpper = Math.min(n - k, data.c - s);
					if (curUpper < upper) {
						if (upper >= 0) {
							bin = (bin + MOD - diff[diffIndex--]) % MOD;
						}
						upper--;
					}
					b[s] = (b[s] + data.a * bin) % MOD;
				}
			});
			System.out.println(
					IntStream.rangeClosed(1, k).mapToObj(i -> String.valueOf(b[i])).collect(Collectors.joining(" ")));
		}
	}

	/**
	 * 初期化処理
	 */
	private static void init() {
		fact = new int[MOD];
		fact[0] = 1;
		IntStream.range(1, MOD).forEach(i -> fact[i] = fact[i - 1] * i % MOD);
		invFact = new int[MOD];
		invFact[MOD - 1] = powMod(fact[MOD - 1], MOD - 2);
		IntStream.iterate(MOD - 2, i -> i >= 0, i -> i - 1).forEach(i -> invFact[i] = invFact[i + 1] * (i + 1) % MOD);
	}

	/**
	 * n_C_r を計算する
	 *
	 * @param n n<MOD
	 * @param r r<MOD
	 * @return n_C_r
	 */
	private static int C(int n, int r) {
		return ((n < 0) || (r < 0) || (n < r)) ? 0 : fact[n] * invFact[r] % MOD * invFact[n - r] % MOD;
	}

	/**
	 * n_C_r を計算する
	 *
	 * @param n
	 * @param r
	 * @return n_C_r
	 */
	private static int binom(int n, int r) {
		if ((n < 0) || (r < 0) || (n < r)) {
			return 0;
		}
		if (n < MOD) {
			return C(n, r);
		}
		int result = 1;
		while (n > 0) {
			if (n % MOD < r % MOD) {
				return 0;
			}
			result = result * C(n % MOD, r % MOD) % MOD;
			n /= MOD;
			r /= MOD;
		}
		return result;
	}

	/**
	 * return {sum_{i=0...r-1} binom(n, i)}
	 *
	 * @param n
	 * @param r
	 * @return return {sum_{i=0...r-1} binom(n, i)}
	 */
	private static int[] binomAcc(int n, int r) {
		if (r <= 0) {
			return new int[] { 0, (0 == r) ? 1 : 0 };
		}
		int[] prev = binomAcc(n / MOD, r / MOD);
		int sum = prev[0], bin = prev[1];
		sum = sum * (1 << (n % MOD)) % MOD;
		for (int i = r / MOD * MOD; i < r; i++) {
			sum = (sum + bin * binom(n % MOD, i % MOD)) % MOD;
		}
		bin = bin * binom(n % MOD, r % MOD) % MOD;
		return new int[] { sum, bin };
	}

	/**
	 * (binom(n, l), ..., binom(n, r))の一覧を作成する
	 *
	 * @param n
	 * @param l
	 * @param r
	 * @return (binom(n, l), ..., binom(n, r))の一覧
	 */
	private static int[] binomEnum(int n, int l, int r) {
		if (l == r) {
			return new int[] { binom(n, r) };
		}
		int[] par = binomEnum(n / MOD, l / MOD, r / MOD);
		int nr = n % MOD, lr = l % MOD, lq = l / MOD;
		int[] result = new int[r - l + 1];
		for (int i = l, ir = lr, iq = lq; i <= r; i++, ir++) {
			if (ir == MOD) {
				ir = 0;
				iq++;
			}
			result[i - l] = par[iq - lq] * binom(nr, ir) % MOD;
		}
		return result;
	}

	/**
	 * n^m mod MODを計算する
	 *
	 * @param n
	 * @param m
	 * @return n^m mod MOD
	 */
	private static int powMod(int n, int m) {
		int result = 1;
		while (m > 0) {
			if (1 == (1 & m)) {
				result = (result * n) % MOD;
			}
			n = (n * n) % MOD;
			m >>= 1;
		}
		return result;
	}

	/**
	 * a,cを格納するクラス
	 */
	private static class Data {
		int a, c;

		Data(int a, int c) {
			this.a = a;
			this.c = c;
		}
	}
}
