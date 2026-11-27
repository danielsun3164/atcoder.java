package other.tessoku_book;

import java.util.Scanner;

public class ProblemB45 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			long a = scanner.nextLong(), b = scanner.nextLong(), c = scanner.nextLong();
			System.out.println((0L == a + b + c) ? "Yes" : "No");
		}
	}
}
