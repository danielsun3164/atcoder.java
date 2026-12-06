package arc.arc001_050.arc001;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA {

	/** 回答の数 */
	private static final int N = 4;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			char[] c = scanner.next().toCharArray();
			Map<Integer, Integer> map = new HashMap<>();
			IntStream.range(0, n).forEach(i -> map.put(c[i] - '0', map.getOrDefault(c[i] - '0', 0) + 1));
			System.out.println(IntStream.rangeClosed(1, N).map(i -> map.getOrDefault(i, 0)).max().getAsInt() + " "
					+ IntStream.rangeClosed(1, N).map(i -> map.getOrDefault(i, 0)).min().getAsInt());
		}
	}
}
