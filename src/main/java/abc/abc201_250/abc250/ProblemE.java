package abc.abc201_250.abc250;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.IntStream;

public class ProblemE {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			int[] aHash = new int[n], bHash = new int[n], aSize = new int[n], bSize = new int[n];
			input(scanner, n, aHash, aSize);
			input(scanner, n, bHash, bSize);
			int q = scanner.nextInt();
			// TLE対策のため、結果をStringBuilderに入れる
			StringBuilder sb = new StringBuilder();
			while (q-- > 0) {
				int x = scanner.nextInt() - 1, y = scanner.nextInt() - 1;
				sb.append(((aHash[x] == bHash[y]) && (aSize[x] == bSize[y])) ? "Yes" : "No")
						.append(System.lineSeparator());
			}
			System.out.print(sb.toString());
			System.out.flush();
		}
	}

	/**
	 * aかbの配列を入力する
	 *
	 * @param scanner
	 * @param n       要素数
	 * @param hash    ハッシュ値を保存する配列
	 * @param size    重複しない要素数を保存する配列
	 */
	private static void input(Scanner scanner, int n, int[] hash, int[] size) {
		Set<String> set = new HashSet<>();
		IntStream.range(0, n).forEach(i -> {
			String a = scanner.next();
			int hashCode = a.hashCode();
			hash[i] = (i > 0) ? ((set.contains(a) ? hash[i - 1] : hash[i - 1] + hashCode * hashCode))
					: hashCode * hashCode;
			set.add(a);
			size[i] = set.size();
		});
	}
}
