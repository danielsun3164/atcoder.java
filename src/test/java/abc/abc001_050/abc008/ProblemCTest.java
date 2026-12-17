package abc.abc001_050.abc008;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemCTest extends TestBase {

	ProblemCTest() {
		TOLERANCE = 1E-6d;
	}

	@Test
	void case1() {
		check("3\n" + "2\n" + "4\n" + "8", 2.166666666667d);
	}

	@Test
	void case2() {
		check("4\n" + "5\n" + "5\n" + "5\n" + "5", 2.0d);
	}

	@Test
	void case3() {
		check("5\n" + "2\n" + "3\n" + "2\n" + "6\n" + "12", 3.1d);
	}
}
