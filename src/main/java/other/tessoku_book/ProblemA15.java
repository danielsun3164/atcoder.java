package other.tessoku_book;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ProblemA15 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			int[] sortedA = Arrays.stream(a).sorted().distinct().toArray();
			Map<Integer, Integer> map = new HashMap<>();
			IntStream.range(0, sortedA.length).forEach(i -> map.put(sortedA[i], i + 1));
			System.out.println(
					IntStream.range(0, n).mapToObj(i -> map.get(a[i]).toString()).collect(Collectors.joining(" ")));
		}
	}
}
