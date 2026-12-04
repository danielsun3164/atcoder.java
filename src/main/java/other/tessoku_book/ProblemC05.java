package other.tessoku_book;

import java.util.Scanner;

public class ProblemC05 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt() - 1;
			System.out.println(String.format("%10s", Integer.toBinaryString(n)).replace(' ', '4').replace('0', '4')
					.replace('1', '7'));
		}
	}
}
