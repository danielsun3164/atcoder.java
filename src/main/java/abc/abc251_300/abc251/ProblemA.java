package abc.abc251_300.abc251;

import java.util.Scanner;

public class ProblemA {

	/** 結果文字列の長さ */
	private static final int N = 6;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			String s = scanner.next();
			System.out.println(s.repeat(N / s.length()));
		}
	}
}
