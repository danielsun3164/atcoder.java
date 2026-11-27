package other.tessoku_book;

import java.util.Scanner;

public class ProblemB04 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			String n = scanner.next();
			System.out.println(Integer.parseInt(n, 2));
		}
	}
}
