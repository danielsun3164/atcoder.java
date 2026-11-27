package other.tessoku_book;

import java.util.Scanner;

public class ProblemA45 {

	/** 青を表す文字 */
	private static final char BLUE = 'B';
	/** 赤を表す文字 */
	private static final char RED = 'R';

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			// n
			scanner.nextInt();
			char c = scanner.next().toCharArray()[0];
			char[] a = scanner.next().toCharArray();
			int b = 0, r = 0;
			for (char ai : a) {
				switch (ai) {
				case BLUE -> b++;
				case RED -> r++;
				}
			}
			if (BLUE == c) {
				if (b >= 1) {
					b--;
				} else if (r >= 2) {
					r -= 2;
				} else {
					System.out.println("No");
					return;
				}
			} else if (RED == c) {
				if (r >= 1) {
					r--;
				} else if (b >= 2) {
					b -= 2;
				} else {
					System.out.println("No");
					return;
				}
			}
			System.out.println(0 == Math.abs(r - b) % 3 ? "Yes" : "No");
		}
	}
}
