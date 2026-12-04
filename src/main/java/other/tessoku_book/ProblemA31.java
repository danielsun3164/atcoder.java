package other.tessoku_book;

import java.util.Scanner;

public class ProblemA31 {

	/** 3 */
	private static final int THREE = 3;
	/** 5 */
	private static final int FIVE = 5;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			long n = scanner.nextLong();
			System.out.println(n / THREE + n / FIVE - n / THREE / FIVE);
		}
	}
}
