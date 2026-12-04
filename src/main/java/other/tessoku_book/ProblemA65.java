package other.tessoku_book;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ProblemA65 {

	// TLE対応のため、必要な変数をメンバ変数に定義
	/** 各社員の部下の一覧 */
	private static List<Integer>[] childrens;
	/** 回答の一覧 */
	private static int[] answer;

	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int n = scanner.nextInt();
			childrens = new List[n];
			IntStream.range(0, n).forEach(i -> childrens[i] = new ArrayList<>());
			IntStream.range(1, n).forEach(i -> childrens[scanner.nextInt() - 1].add(i));
			answer = new int[n];
			Arrays.fill(answer, -1);
			calc(0);
			System.out.println(Arrays.stream(answer).mapToObj(String::valueOf).collect(Collectors.joining(" ")));
		}
	}

	/**
	 * 指定された社員の部下の数を計算する
	 *
	 * @param now 指定された社員
	 * @return 指定された社員の部下の数
	 */
	private static int calc(int now) {
		if (-1 == answer[now]) {
			answer[now] = childrens[now].stream().mapToInt(Integer::intValue).map(child -> calc(child) + 1).sum();
		}
		return answer[now];
	}
}
