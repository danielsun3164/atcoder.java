package other.tessoku_book;

import java.util.Scanner;

public class ProblemA28 {

	/** mod対象数字 */
	private static final int MOD = 10_000;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), now = 0;
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			while (n-- > 0) {
				String t = scanner.next();
				int a = scanner.nextInt();
				now = switch (t) {
				case "+" -> (now + a) % MOD;
				case "-" -> (now - a + MOD) % MOD;
				default -> now * a % MOD;
				};
				sb.append(now).append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}
}
