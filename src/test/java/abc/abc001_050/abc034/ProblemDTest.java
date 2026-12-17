package abc.abc001_050.abc034;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemDTest extends TestBase {

	ProblemDTest() {
		TOLERANCE = 1E-9d;
	}

	@Test
	void case1() {
		check("3 2\n" + "100 15\n" + "300 20\n" + "200 30", 25.0d);
	}

	@Test
	void case2() {
		check("4 3\n" + "16 51\n" + "51 64\n" + "61 57\n" + "4 26", 59.039062499999993d);
	}
}
