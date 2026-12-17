package abc.abc001_050.abc026;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemBTest extends TestBase {

	ProblemBTest() {
		TOLERANCE = 1E-6d;
	}

	@Test
	void case1() {
		check("3\n" + "1\n" + "2\n" + "3", 18.8495559215d);
	}

	@Test
	void case2() {
		check("6\n" + "15\n" + "2\n" + "3\n" + "7\n" + "6\n" + "9", 508.938009881546d);
	}
}
