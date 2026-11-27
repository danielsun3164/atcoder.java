package other.tessoku_book;

import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ProblemA02 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt(), x = scanner.nextInt();
			Set<Integer> set = IntStream.range(0, n).map(i -> scanner.nextInt()).boxed().collect(Collectors.toSet());
			System.out.println(set.contains(x) ? "Yes" : "No");
		}
	}
}
