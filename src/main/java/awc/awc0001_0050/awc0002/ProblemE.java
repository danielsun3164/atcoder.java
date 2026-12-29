package awc.awc0001_0050.awc0002;

import java.util.Arrays;
import java.util.NavigableMap;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.stream.LongStream;

public class ProblemE {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long s = scanner.nextLong();
			long[] a1 = LongStream.range(0, n / 2).map(_ -> scanner.nextLong()).toArray(),
					a2 = LongStream.range(n / 2, n).map(_ -> scanner.nextLong()).toArray();
			NavigableMap<Long, Long> map1 = createMap(a1), map2 = createMap(a2);
			System.out.println(map1.keySet().stream().filter(key -> key <= s)
					.mapToLong(key -> map1.get(key).longValue() * map2.getOrDefault(s - key, 0L)).sum());
		}
	}

	/**
	 * 配列aのお菓子の組み合わせで値段と選び方のMapを作成する
	 *
	 * @param a
	 * @return 配列aのお菓子の組み合わせで値段と選び方のMap
	 */
	private static NavigableMap<Long, Long> createMap(long[] a) {
		TreeMap<Long, Long> map = new TreeMap<>();
		map.put(0L, 1L);
		Arrays.stream(a).forEach(ai -> {
			@SuppressWarnings("unchecked")
			NavigableMap<Long, Long> oldMap = (NavigableMap<Long, Long>) map.clone();
			oldMap.entrySet().forEach(entry -> {
				long key = entry.getKey() + ai;
				map.put(key, map.getOrDefault(key, 0L) + entry.getValue());
			});
		});
		return map;
	}
}
