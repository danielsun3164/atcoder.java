package abc.abc001_050.abc022;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemDTest extends TestBase {

	ProblemDTest() {
		TOLERANCE = 1E-6d;
	}

	@Test
	void case1() {
		check("4\n" + "0 0\n" + "0 1\n" + "1 0\n" + "1 1\n" + "0 2\n" + "2 0\n" + "-2 0\n" + "0 -2", 2.8284271247d);
	}

	@Test
	void case2() {
		check("6\n" + "3 4\n" + "1 3\n" + "4 3\n" + "2 2\n" + "0 1\n" + "2 0\n" + "5 5\n" + "-1 2\n" + "-1 -3\n"
				+ "2 1\n" + "2 6\n" + "4 -3", 2.2360679775d);
	}
}
