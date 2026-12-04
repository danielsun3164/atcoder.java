package other.tessoku_book;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ProblemB63 {

	/** 最大値 */
	private static final int INF = Integer.MAX_VALUE >> 1;
	/** 壁を表す文字 */
	private static final char WALL = '#';
	/** X座標の差分 */
	private static final int[] XS = { -1, 1, 0, 0 };
	/** Y座標の差分 */
	private static final int[] YS = { 0, 0, -1, 1 };

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int r = scanner.nextInt(), c = scanner.nextInt(), sx = scanner.nextInt() - 1, sy = scanner.nextInt() - 1,
					gx = scanner.nextInt() - 1, gy = scanner.nextInt() - 1;
			char[][] m = IntStream.range(0, r).mapToObj(i -> scanner.next().toCharArray()).toArray(char[][]::new);
			int[][] dist = new int[r][c];
			IntStream.range(0, r).forEach(i -> Arrays.fill(dist[i], INF));
			dist[sx][sy] = 0;
			Queue<Data> que = new ArrayDeque<>();
			que.add(new Data(sx, sy));
			while (!que.isEmpty()) {
				Data now = que.poll();
				IntStream.range(0, XS.length).forEach(i -> {
					int nx = now.x + XS[i], ny = now.y + YS[i];
					if ((nx >= 0) && (nx < r) && (ny >= 0) && (ny < c) && (m[nx][ny] != WALL)
							&& (dist[now.x][now.y] + 1 < dist[nx][ny])) {
						dist[nx][ny] = dist[now.x][now.y] + 1;
						que.add(new Data(nx, ny));
					}
				});
			}
			System.out.println(dist[gx][gy]);
		}
	}

	/**
	 * x,yを格納するクラス
	 */
	private static class Data {
		int x, y;

		Data(int x, int y) {
			super();
			this.x = x;
			this.y = y;
		}
	}
}
