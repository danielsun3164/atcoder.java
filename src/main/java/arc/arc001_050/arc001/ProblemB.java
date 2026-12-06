package arc.arc001_050.arc001;

import java.util.Scanner;

public class ProblemB {

	/** 温度差とボタンを押す最小回数 */
	private static final int[] DATAS = { 0, 1, 2, 3, 2, 1, 2, 3, 3, 2, 1 };
	/** 10度 */
	private static final int N = 10;

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int a = scanner.nextInt(), b = scanner.nextInt();
			int d = Math.abs(a - b), answer = 0;
			while (d > N) {
				d -= N;
				answer += DATAS[N];
			}
			answer += DATAS[d];
			System.out.println(answer);
		}
	}
}
