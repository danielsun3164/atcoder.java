package other.tessoku_book;

import java.util.Scanner;

public class ProblemA04 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			System.out.println(String.format("%10s", Integer.toBinaryString(n)).replaceAll("\\ ", "0"));
		}
	}
}
