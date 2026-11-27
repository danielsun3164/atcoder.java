package other.tessoku_book;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemC15 {

	/** 一日の秒数 */
	private static final int N = 86_400;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			int[] l = new int[n], r = new int[n], countL = new int[N + k + 1], countR = new int[N + k + 1];
			IntStream.range(0, n).forEach(i -> {
				l[i] = scanner.nextInt();
				r[i] = scanner.nextInt() + k;
			});
			Arrays.fill(countL, 0);
			Arrays.fill(countR, 0);
			// 左から区間スケジューリング(Part2:貪欲法)
			Data[] datas1 = IntStream.range(0, n).mapToObj(i -> new Data(l[i], r[i]))
					.sorted((a, b) -> (a.r == b.r) ? Integer.compare(a.l, b.l) : Integer.compare(a.r, b.r))
					.toArray(Data[]::new);
			int currentTime1 = 0, num1 = 0;
			for (Data data : datas1) {
				if (currentTime1 <= data.l) {
					currentTime1 = data.r;
					num1++;
					countL[currentTime1] = num1;
				}
			}
			// 右から区間スケジューリング(Part2:貪欲法)
			Data[] datas2 = IntStream.range(0, n).mapToObj(i -> new Data(l[i], r[i]))
					.sorted((a, b) -> (a.l == b.l) ? Integer.compare(b.r, a.r) : Integer.compare(b.l, a.l))
					.toArray(Data[]::new);
			int currentTime2 = N + k, num2 = 0;
			for (Data data : datas2) {
				if (currentTime2 >= data.r) {
					currentTime2 = data.l;
					num2++;
					countR[currentTime2] = num2;
				}
			}
			IntStream.rangeClosed(1, N + k).forEach(i -> countL[i] = Math.max(countL[i], countL[i - 1]));
			IntStream.iterate(N + k - 1, i -> i >= 0, i -> i - 1)
					.forEach(i -> countR[i] = Math.max(countR[i], countR[i + 1]));
			// TLE対応のため、出力はStringBuilderを使用
			StringBuilder sb = new StringBuilder();
			IntStream.range(0, n)
					.forEach(i -> sb.append(countL[l[i]] + 1 + countR[r[i]]).append(System.lineSeparator()));
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	/**
	 * 会議を表すクラス
	 */
	private static class Data {
		int l, r;

		Data(int l, int r) {
			this.l = l;
			this.r = r;
		}
	}
}
