package abc.abc001_050.abc028;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemDTest extends TestBase {

	ProblemDTest() {
		TOLERANCE = 1E-9d;
	}

	@Test
	void case1() {
		check("3 2", 0.48148148148148148148d);
	}

	@Test
	void case2() {
		check("3 1", 0.25925925925925925926d);
	}

	@Test
	void case3() {
		check("765 573", 0.00147697396984624371d);
	}
}
