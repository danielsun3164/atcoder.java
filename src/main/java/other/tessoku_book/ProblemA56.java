package other.tessoku_book;

import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA56 {

	/** mod対象数字 */
	private static final long MOD = Integer.MAX_VALUE;
	/** 100 */
	private static final long M = 100L;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), q = scanner.nextInt();
			char[] s = scanner.next().toCharArray();
			long[] h = new long[n + 1], powM = new long[n + 1];
			h[0] = 0L;
			IntStream.range(0, n).forEach(i -> h[i + 1] = (h[i] * M + (s[i] - 'a' + 1)) % MOD);
			powM[0] = 1L;
			IntStream.range(0, n).forEach(i -> powM[i + 1] = powM[i] * M % MOD);
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				int a = scanner.nextInt(), b = scanner.nextInt(), c = scanner.nextInt(), d = scanner.nextInt();
				long hash1 = (h[b] - h[a - 1] * powM[b - a + 1] % MOD + MOD) % MOD,
						hash2 = (h[d] - h[c - 1] * powM[d - c + 1] % MOD + MOD) % MOD;
				sb.append((hash1 == hash2) ? "Yes" : "No").append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
