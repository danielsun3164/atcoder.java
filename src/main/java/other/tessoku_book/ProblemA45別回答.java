package other.tessoku_book;

import java.util.Scanner;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemA45別回答 {

	/** 青を表す文字 */
	private static final char BLUE = 'B';
	/** 赤を表す文字 */
	private static final char RED = 'R';
	/** 白青赤を表す文字列 */
	private static final char[] WBR = "WBR".toCharArray();

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			// n
			scanner.nextInt();
			char c = scanner.next().toCharArray()[0];
			char[] a = scanner.next().toCharArray();
			int score = 0;
			for (char ai : a) {
				switch (ai) {
				case BLUE -> score++;
				case RED -> score += 2;
				}
			}
			System.out.println((c == WBR[score % 3]) ? "Yes" : "No");
		}
	}
}
