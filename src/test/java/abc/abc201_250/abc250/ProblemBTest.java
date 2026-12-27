package abc.abc201_250.abc250;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemBTest extends TestBase {

	@Test
	void case1() {
		check("4 3 2",
				"..##..##" + LF + "..##..##" + LF + "..##..##" + LF + "##..##.." + LF + "##..##.." + LF + "##..##.."
						+ LF + "..##..##" + LF + "..##..##" + LF + "..##..##" + LF + "##..##.." + LF + "##..##.." + LF
						+ "##..##..");
	}

	@Test
	void case2() {
		check("5 1 5", ".....#####.....#####....." + LF + "#####.....#####.....#####" + LF + ".....#####.....#####....."
				+ LF + "#####.....#####.....#####" + LF + ".....#####.....#####.....");
	}

	@Test
	void case3() {
		check("4 4 1",
				".#.#" + LF + ".#.#" + LF + ".#.#" + LF + ".#.#" + LF + "#.#." + LF + "#.#." + LF + "#.#." + LF + "#.#."
						+ LF + ".#.#" + LF + ".#.#" + LF + ".#.#" + LF + ".#.#" + LF + "#.#." + LF + "#.#." + LF
						+ "#.#." + LF + "#.#.");
	}

	@Test
	void case4() {
		check("1 4 4", "...." + LF + "...." + LF + "...." + LF + "....");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc250/B");
	}
}
