package abc.abc251_300.abc251;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;
import java.util.stream.IntStream;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemFTest extends TestBase {

	/** 祖先判定用 */
	private int[] inCount, outCount;
	private int counter;

	void check(int n, int m, int[] u, int[] v) {
		in.input(n + " " + m);
		Map<Edge, Integer> map = new HashMap<>();
		IntStream.range(0, m).forEach(i -> {
			in.input(u[i] + " " + v[i]);
			map.put(new Edge(u[i], v[i]), i);
		});
		execute();
		String[] lines = out.toString().split("\\R");
		assertEquals(2 * n - 2, lines.length);
		try (InputStream is = new ByteArrayInputStream(out.toByteArray()); Scanner scanner = new Scanner(is)) {
			boolean[] used = new boolean[m];
			Arrays.fill(used, false);
			input(n, map, scanner, used);
			IntStream.range(0, m).filter(i -> !used[i])
					.forEach(i -> assertTrue(isAncestor(u[i], v[i]) || isAncestor(v[i], u[i]), u[i] + "," + v[i]));
			Arrays.fill(used, false);
			input(n, map, scanner, used);
			IntStream.range(0, m).filter(i -> !used[i])
					.forEach(i -> assertTrue(!isAncestor(u[i], v[i]) && !isAncestor(v[i], u[i]), u[i] + "," + v[i]));
		} catch (IOException e) {
			e.printStackTrace();
			fail(e);
		}
	}

	/**
	 * n-1行の辺を入力し、根が1の各ノードの子孫のSetの配列を作成する
	 *
	 * @param n       ノード数
	 * @param map     各辺のインデックス
	 * @param scanner
	 * @param used    与えられた辺が使われているかどうか
	 */
	private void input(int n, Map<Edge, Integer> map, Scanner scanner, boolean[] used) {
		@SuppressWarnings("unchecked")
		List<Integer>[] edges = new List[n + 1];
		IntStream.rangeClosed(0, n).forEach(i -> edges[i] = new ArrayList<>());
		IntStream.range(0, n - 1).forEach(_ -> {
			int x = scanner.nextInt(), y = scanner.nextInt();
			assertTrue((1 <= x) && (x <= n));
			assertTrue((1 <= y) && (y <= n));
			Edge edge = new Edge(x, y);
			assertTrue(map.containsKey(edge));
			assertFalse(used[map.get(edge)]);
			used[map.get(edge)] = true;
			edges[x].add(y);
			edges[y].add(x);
		});
		boolean[] visited = new boolean[n + 1];
		Arrays.fill(visited, false);
		inCount = new int[n + 1];
		outCount = new int[n + 1];
		counter = 0;
		dfs(edges, visited, 1);
	}

	/**
	 * 祖先判定用のカウンタを再帰的に計算する
	 *
	 * @param edges   辺の一覧
	 * @param visited 各ノードが使用されたかどうかの配列
	 * @param now     現在計算中のノード
	 */
	void dfs(List<Integer>[] edges, boolean[] visited, int now) {
		inCount[now] = counter++;
		visited[now] = true;
		for (int next : edges[now]) {
			if (!visited[next]) {
				dfs(edges, visited, next);
			}
		}
		outCount[now] = counter++;
	}

	/**
	 * aがbの祖先かどうかをチェックする
	 *
	 * @param a
	 * @param b
	 * @return aがbの祖先かどうか
	 */
	boolean isAncestor(int a, int b) {
		return (inCount[a] <= inCount[b]) && (outCount[b] <= outCount[a]);
	}

	@Test
	void case1() {
		check(6, 8, new int[] { 5, 4, 1, 3, 1, 2, 1, 4 }, new int[] { 1, 3, 4, 5, 2, 6, 6, 2 });
	}

	@Test
	void case2() {
		check(4, 3, new int[] { 3, 1, 1 }, new int[] { 1, 2, 4 });
	}

	/**
	 * from,toを格納するクラス
	 */
	private static class Edge {
		int from, to;

		Edge(int from, int to) {
			this.from = Math.min(from, to);
			this.to = Math.max(from, to);
		}

		@Override
		public int hashCode() {
			return Objects.hash(from, to);
		}

		@Override
		public boolean equals(Object obj) {
			if (obj instanceof Edge edge) {
				return (from == edge.from) && (to == edge.to);
			}
			return false;
		}
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC251/F", (inputIs, expectedIs) -> {
			try (Scanner inputScanner = new Scanner(inputIs)) {
				int n = inputScanner.nextInt(), m = inputScanner.nextInt();
				int[] u = new int[m], v = new int[m];
				IntStream.range(0, m).forEach(i -> {
					u[i] = inputScanner.nextInt();
					v[i] = inputScanner.nextInt();
				});
				check(n, m, u, v);
			}
		});
	}
}
