package other.tessoku_book;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 解説通りに実装したソースコード
 */
public class ProblemC08 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			char[][] s = new char[n][];
			int[] t = new int[n];
			IntStream.range(0, n).forEach(i -> {
				s[i] = scanner.next().toCharArray();
				t[i] = scanner.nextInt();
			});
			List<Integer> list = IntStream.rangeClosed(0, 9999).filter(i -> check(s, t, i)).boxed()
					.collect(Collectors.toList());
			System.out.println((list.size() > 1) ? "Can't Solve" : convert(list.get(0)));
		}
	}

	/**
	 * 当選番号がvalueの場合、番号一覧と何等の一覧が合っているかどうかをチェックする
	 *
	 * @param s     番号一覧
	 * @param t     何等の一覧
	 * @param value 当選番号の数字
	 * @return 当選番号がvalueの場合、番号一覧と何等の一覧が合っているかどうか
	 */
	private static boolean check(char[][] s, int[] t, int value) {
		int n = s.length;
		char[] c = convert(value).toCharArray();
		for (int i = 0; i < n; i++) {
			if (t[i] != check(s[i], c)) {
				return false;
			}
		}
		return true;
	}

	/**
	 * valueを4桁の番号へ変換する
	 *
	 * @param value
	 * @return 4桁の番号
	 */
	private static String convert(int value) {
		return String.format("%04d", value);
	}

	/**
	 * sが何等かをチェックする
	 *
	 * @param s
	 * @param value 当選番号
	 * @return sが何等か
	 */
	private static int check(char[] s, char[] value) {
		int count = (int) IntStream.range(0, s.length).filter(i -> s[i] == value[i]).count();
		return switch (count) {
		case 4 -> 1;
		case 3 -> 2;
		default -> 3;
		};
	}
}
