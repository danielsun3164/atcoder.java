package other.tessoku_book;

import java.util.Scanner;

public class ProblemC01 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			System.out.println(n + n / 10);
		}
	}
}
