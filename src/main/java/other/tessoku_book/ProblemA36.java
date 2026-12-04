package other.tessoku_book;

import java.util.Scanner;

public class ProblemA36 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			System.out.println(((k >= 2 * n - 2) && (0 == (1 & (k - 2 * n - 2)))) ? "Yes" : "No");
		}
	}
}
