package awc.awc0001_0050.awc0001;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemBTest extends TestBase {

	@Test
	void case1() {
		check("5 60 80\n" + "55 72 80 90 65", "3");
	}

	@Test
	void case2() {
		check("8 50 70\n" + "45 70 60 70 80 55 30 68", "2");
	}

	@Test
	void case3() {
		check("10 40 60\n" + "35 100 25 55 60 60 75 42 38 90", "5");
	}
}
