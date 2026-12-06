package abc.abc201_250.abc249;

import java.util.Scanner;

public class ProblemA {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int a = scanner.nextInt(), b = scanner.nextInt(), c = scanner.nextInt(), d = scanner.nextInt(),
					e = scanner.nextInt(), f = scanner.nextInt(), x = scanner.nextInt();
			int takahashi = x / (a + c) * a * b + Math.min(x % (a + c), a) * b,
					aoki = x / (d + f) * d * e + Math.min(x % (d + f), d) * e;
			System.out.println((takahashi == aoki) ? "Draw" : ((takahashi > aoki) ? "Takahashi" : "Aoki"));
		}
	}
}
