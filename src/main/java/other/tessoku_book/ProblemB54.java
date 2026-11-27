package other.tessoku_book;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB54 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			Map<Integer, Long> map = new HashMap<>();
			IntStream.range(0, n).forEach(i -> {
				int a = scanner.nextInt();
				map.put(a, map.getOrDefault(a, 0L) + 1);
			});
			System.out.println(
					map.entrySet().stream().mapToLong(entry -> entry.getValue() * (entry.getValue() - 1) / 2).sum());
		}
	}
}
