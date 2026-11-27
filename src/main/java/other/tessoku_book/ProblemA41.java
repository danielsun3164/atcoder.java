package other.tessoku_book;

import java.util.Scanner;

public class ProblemA41 {

	/** 連続で塗り替えるタイルの数 */
	private static final int N = 3;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			@SuppressWarnings("unused")
			int n = scanner.nextInt();
			char[] s = scanner.next().toCharArray();
			char prev = ' ';
			int count = 0, maxCount = 0;
			for (char c : s) {
				if (prev != c) {
					count = 1;
					prev = c;
				} else {
					count++;
				}
				maxCount = Math.max(count, maxCount);
			}
			System.out.println((maxCount >= N) ? "Yes" : "No");
		}
	}
}
