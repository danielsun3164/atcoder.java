package abc.abc201_250.abc250;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA {

	/** 座標の差分の配列 */
	private static final int[] XS = { 1, -1, 0, 0 };
	private static final int[] YS = { 0, 0, 1, -1 };

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int h = scanner.nextInt(), w = scanner.nextInt(), r = scanner.nextInt(), c = scanner.nextInt();
			System.out.println(IntStream.range(0, XS.length).filter(i -> {
				int nr = r + XS[i], nc = c + YS[i];
				return (nr >= 1) && (nr <= h) && (nc >= 1) && (nc <= w);
			}).count());
		}
	}
}
