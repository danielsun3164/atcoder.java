package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB09 {

	/** 座標の最大値 */
	private static final int N = 1500;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[][] sum = new int[N + 1][N + 1];
			IntStream.rangeClosed(0, N).forEach(i -> Arrays.fill(sum[i], 0));
			IntStream.range(0, n).forEach(i -> {
				int a = scanner.nextInt(), b = scanner.nextInt(), c = scanner.nextInt(), d = scanner.nextInt();
				sum[a][b]++;
				sum[c][b]--;
				sum[a][d]--;
				sum[c][d]++;
			});
			IntStream.range(1, N).forEach(i -> IntStream.range(0, N).forEach(j -> sum[i][j] += sum[i - 1][j]));
			IntStream.range(1, N).forEach(j -> IntStream.range(0, N).forEach(i -> sum[i][j] += sum[i][j - 1]));
			System.out.println(IntStream.range(0, N)
					.map(i -> (int) IntStream.range(0, N).filter(j -> sum[i][j] > 0).count()).sum());
		}
	}
}
