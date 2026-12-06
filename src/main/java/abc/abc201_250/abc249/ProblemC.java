package abc.abc201_250.abc249;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemC {

	/** アルファベットの文字数 */
	private static final int N = 26;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			int[] s = new int[n];
			Arrays.fill(s, 0);
			IntStream.range(0, n).forEach(i -> {
				char[] si = scanner.next().toCharArray();
				for (char c : si) {
					s[i] |= (1 << (c - 'a'));
				}
			});
			int[] count = new int[N];
			System.out.println(IntStream.range(1, 1 << n).map(bit -> {
				Arrays.fill(count, 0);
				IntStream.range(0, n).filter(i -> (bit & (1 << i)) > 0).forEach(
						i -> IntStream.range(0, N).filter(j -> (s[i] & (1 << j)) > 0).forEach(j -> count[j]++));
				return (int) Arrays.stream(count).filter(ci -> ci == k).count();
			}).max().getAsInt());
		}
	}
}
