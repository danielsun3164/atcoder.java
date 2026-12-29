package awc.awc0001_0050.awc0002;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/**
 * 解説通りに実装したソースコード
 *
 * 解説通りListで実装
 */
public class ProblemE別回答 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			long s = scanner.nextLong();
			long[] a1 = LongStream.range(0, n / 2).map(_ -> scanner.nextLong()).toArray(),
					a2 = LongStream.range(n / 2, n).map(_ -> scanner.nextLong()).toArray();
			List<Long> list1 = createList(a1), list2 = createList(a2);
			System.out.println(list1.stream().filter(l1 -> l1 <= s)
					.mapToLong(l1 -> ~Collections.binarySearch(list2, s - l1, (x, y) -> (x.compareTo(y) > 0) ? 1 : -1)
							- ~Collections.binarySearch(list2, s - l1, (x, y) -> (x.compareTo(y) >= 0) ? 1 : -1))
					.sum());
		}
	}

	/**
	 * 配列aのお菓子の組み合わせで値段の一覧を作成する
	 *
	 * @param a
	 * @return 配列aのお菓子の組み合わせで値段の一覧
	 */
	private static List<Long> createList(long[] a) {
		List<Long> list = new ArrayList<>();
		int n = a.length;
		IntStream.range(0, 1 << n).forEach(
				bit -> list.add(IntStream.range(0, n).filter(i -> 1 == ((bit >> i) & 1)).mapToLong(i -> a[i]).sum()));
		Collections.sort(list);
		return list;
	}
}
