package other.tessoku_book;

import java.util.Scanner;

public class ProblemB01 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int a = scanner.nextInt(), b = scanner.nextInt();
			System.out.println(a + b);
		}
	}
}
