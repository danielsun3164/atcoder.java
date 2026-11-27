package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB56 {

	/** mod対象数字 */
	private static final long MOD = Integer.MAX_VALUE;
	/** 100 */
	private static final long M = 100L;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), q = scanner.nextInt();
			char[] s = scanner.next().toCharArray();
			long[] h1 = new long[n + 1], h2 = new long[n + 1], powM = new long[n + 1];
			h1[0] = 0L;
			IntStream.range(0, n).forEach(i -> h1[i + 1] = (h1[i] * M + (s[i] - 'a' + 1)) % MOD);
			h2[n] = 0L;
			IntStream.iterate(n - 1, i -> i >= 0, i -> i - 1)
					.forEach(i -> h2[i] = (h2[i + 1] * M + (s[i] - 'a' + 1)) % MOD);
			powM[0] = 1L;
			IntStream.range(0, n).forEach(i -> powM[i + 1] = powM[i] * M % MOD);
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				int l = scanner.nextInt(), r = scanner.nextInt();
				int m1 = (l + r) >> 1, m2 = (l + r + 1) >> 1;
				long hash1 = (h1[m1] - h1[l - 1] * powM[m1 - l + 1] % MOD + MOD) % MOD,
						hash2 = (h2[m2 - 1] - h2[r] * powM[r - m2 + 1] % MOD + MOD) % MOD;
				sb.append((hash1 == hash2) ? "Yes" : "No").append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
