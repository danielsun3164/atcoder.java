package abc.abc251_300.abc251;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemGTest extends TestBase {

	@Test
	void case1() {
		check("5\n" + "-2 -3\n" + "0 -2\n" + "1 0\n" + "0 2\n" + "-2 1\n" + "2\n" + "0 1\n" + "1 0\n" + "6\n" + "0 0\n"
				+ "1 0\n" + "0 1\n" + "1 1\n" + "-1 -1\n" + "-1 -2",
				"Yes" + LF + "No" + LF + "Yes" + LF + "Yes" + LF + "Yes" + LF + "No");
	}

	@Test
	void case2() {
		check("10\n" + "45 100\n" + "-60 98\n" + "-95 62\n" + "-95 28\n" + "-78 -41\n" + "-54 -92\n" + "-8 -99\n"
				+ "87 -94\n" + "98 23\n" + "87 91\n" + "5\n" + "-57 -40\n" + "-21 -67\n" + "25 39\n" + "-30 25\n"
				+ "39 -20\n" + "16\n" + "4 5\n" + "-34 -8\n" + "-63 53\n" + "78 84\n" + "19 -16\n" + "64 9\n"
				+ "-13 7\n" + "13 53\n" + "-20 4\n" + "2 -7\n" + "3 18\n" + "-12 10\n" + "-69 -93\n" + "2 9\n"
				+ "27 64\n" + "-92 -100",
				"Yes" + LF + "Yes" + LF + "No" + LF + "No" + LF + "Yes" + LF + "No" + LF + "Yes" + LF + "No" + LF
						+ "Yes" + LF + "Yes" + LF + "Yes" + LF + "Yes" + LF + "No" + LF + "Yes" + LF + "No" + LF
						+ "No");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC251/G");
	}
}
