package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA61Test extends TestBase {

	@Test
	void case1() {
		check("5 4\n" + "1 2\n" + "2 3\n" + "3 4\n" + "3 5",
				"1: {2}" + LF + "2: {1, 3}" + LF + "3: {2, 4, 5}" + LF + "4: {3}" + LF + "5: {3}");
	}

	@Test
	void case2() {
		check("15 30\n" + "6 9\n" + "9 10\n" + "2 9\n" + "9 12\n" + "2 14\n" + "1 4\n" + "4 6\n" + "1 3\n" + "4 14\n"
				+ "1 6\n" + "9 11\n" + "2 6\n" + "3 9\n" + "5 9\n" + "4 9\n" + "11 15\n" + "1 13\n" + "4 13\n" + "8 9\n"
				+ "9 13\n" + "5 15\n" + "3 5\n" + "8 10\n" + "2 4\n" + "9 14\n" + "1 9\n" + "2 8\n" + "6 13\n" + "7 9\n"
				+ "9 15",
				"1: {3, 4, 6, 9, 13}" + LF + "2: {4, 6, 8, 9, 14}" + LF + "3: {1, 5, 9}" + LF
						+ "4: {1, 2, 6, 9, 13, 14}" + LF + "5: {3, 9, 15}" + LF + "6: {1, 2, 4, 9, 13}" + LF + "7: {9}"
						+ LF + "8: {2, 9, 10}" + LF + "9: {1, 2, 3, 4, 5, 6, 7, 8, 10, 11, 12, 13, 14, 15}" + LF
						+ "10: {8, 9}" + LF + "11: {9, 15}" + LF + "12: {9}" + LF + "13: {1, 4, 6, 9}" + LF
						+ "14: {2, 4, 9}" + LF + "15: {5, 9, 11}");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A61");
	}
}
