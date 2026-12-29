package awc.awc0001_0050.awc0002;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), k = scanner.nextInt();
			Map<Integer, Integer> map = new HashMap<>();
			IntStream.range(0, n).forEach(i -> map.putIfAbsent(scanner.nextInt(), i + 1));
			System.out.println(map.getOrDefault(k, -1));
		}
	}
}
