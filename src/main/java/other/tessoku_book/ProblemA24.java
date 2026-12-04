package other.tessoku_book;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemA24 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] a = IntStream.range(0, n).map(i -> scanner.nextInt()).toArray();
			List<Integer> list = new ArrayList<>();
			IntStream.range(0, n).forEach(i -> {
				int index = Collections.binarySearch(list, a[i]);
				index = (index < 0) ? ~index : index;
				if (index == list.size()) {
					list.add(a[i]);
				} else {
					list.set(index, a[i]);
				}
			});
			System.out.println(list.size());
		}
	}
}
