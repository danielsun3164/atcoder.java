package abc.abc251_300.abc251;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemD {

	/** 最小グループ単位 */
	private static final int N = 100;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int w = scanner.nextInt();
			int n = (w < N) ? 1 : ((w < N * N) ? 2 : 3);
			int[] answers = IntStream.range(1, N).flatMap(i -> IntStream.range(0, n).map(j -> i * pow(N, j)))
					.filter(ai -> ai <= w).toArray();
			System.out.println(answers.length);
			System.out.println(Arrays.stream(answers).mapToObj(String::valueOf).collect(Collectors.joining(" ")));
		}
	}

	/**
	 * n^m を計算する
	 *
	 * @param n
	 * @param m
	 * @return n^m
	 */
	private static int pow(int n, int m) {
		return IntStream.range(0, m).reduce(1, (s, i) -> s * n);
	}
}
