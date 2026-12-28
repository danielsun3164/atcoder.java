package awc.awc0001_0050.awc0001;

import java.util.NavigableMap;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.stream.IntStream;

public class ProblemE {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			int[] h = IntStream.range(0, n).map(_ -> scanner.nextInt()).toArray();
			NavigableMap<Integer, Integer> map = new TreeMap<>();
			IntStream.range(0, k).forEach(i -> map.put(h[i], map.getOrDefault(h[i], 0) + 1));
			int answer = map.lastKey() - map.firstKey();
			for (int i = k; i < n; i++) {
				map.put(h[i], map.getOrDefault(h[i], 0) + 1);
				if (1 == map.get(h[i - k])) {
					map.remove(h[i - k]);
				} else {
					map.put(h[i - k], map.get(h[i - k]) - 1);
				}
				answer = Math.max(answer, map.lastKey() - map.firstKey());
			}
			System.out.println(answer);
		}
	}
}
