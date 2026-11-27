package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA64Test extends TestBase {

	@Test
	void case1() {
		check("6 7\n" + "1 2 15\n" + "1 4 20\n" + "2 3 65\n" + "2 5 4\n" + "3 6 50\n" + "4 5 30\n" + "5 6 8",
				"0" + LF + "15" + LF + "77" + LF + "20" + LF + "19" + LF + "27");
	}

	@Test
	void case2() {
		check("15 30\n" + "10 11 23\n" + "11 13 24\n" + "5 8 22\n" + "10 15 18\n" + "12 14 15\n" + "2 10 11\n"
				+ "4 7 15\n" + "5 7 15\n" + "7 9 8\n" + "8 12 1\n" + "5 14 1\n" + "10 14 17\n" + "10 12 11\n"
				+ "8 10 6\n" + "7 14 28\n" + "6 9 1\n" + "1 10 19\n" + "4 5 4\n" + "9 10 21\n" + "7 10 21\n"
				+ "4 10 29\n" + "5 10 8\n" + "4 14 8\n" + "11 12 24\n" + "10 13 13\n" + "3 10 1\n" + "5 12 24\n"
				+ "2 15 23\n" + "6 10 18\n" + "6 15 25",
				"0" + LF + "30" + LF + "20" + LF + "31" + LF + "27" + LF + "37" + LF + "40" + LF + "25" + LF + "38" + LF
						+ "19" + LF + "42" + LF + "26" + LF + "32" + LF + "28" + LF + "37");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A64");
	}
}
