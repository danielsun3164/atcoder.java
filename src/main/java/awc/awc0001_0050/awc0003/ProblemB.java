package awc.awc0001_0050.awc0003;

import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			String[] l = new String[n], r = new String[n];
			IntStream.range(0, n).forEach(i -> {
				l[i] = scanner.next();
				r[i] = scanner.next();
			});
			System.out.println(IntStream.range(1, n).filter(i -> l[i].equals(r[i - 1])).count());
		}
	}
}
