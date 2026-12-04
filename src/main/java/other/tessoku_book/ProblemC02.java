package other.tessoku_book;

import java.util.Map.Entry;
import java.util.NavigableMap;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.stream.IntStream;

public class ProblemC02 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			NavigableMap<Integer, Integer> map = new TreeMap<>();
			IntStream.range(0, n).forEach(_ -> {
				int a = scanner.nextInt();
				map.put(a, map.getOrDefault(a, 0) + 1);
			});
			System.out.println(popLast(map) + popLast(map));
		}
	}

	/**
	 * mapに保存されている最大値をpopする
	 *
	 * @param map
	 * @return mapに保存されている最大値
	 */
	private static int popLast(NavigableMap<Integer, Integer> map) {
		Entry<Integer, Integer> entry = map.lastEntry();
		if (entry.getValue() == 1) {
			map.remove(entry.getKey());
		} else {
			map.put(entry.getKey(), entry.getValue() - 1);
		}
		return entry.getKey();
	}
}
