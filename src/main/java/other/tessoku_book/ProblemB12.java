package other.tessoku_book;

import java.util.Scanner;

public class ProblemB12 {

	/** 誤差 */
	private static final double TOLERANCE = 1E-4d;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			double ng = 0.0d, ok = n;
			while (ok > ng + TOLERANCE) {
				double med = (ok + ng) / 2.0;
				double f = med * med * med + med;
				if (f < n) {
					ng = med;
				} else {
					ok = med;
				}
			}
			System.out.println(ok);
		}
	}
}
