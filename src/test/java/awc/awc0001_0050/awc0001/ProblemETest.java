package awc.awc0001_0050.awc0001;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemETest extends TestBase {

	@Test
	void case1() {
		check("5 3\n" + "2 5 1 8 4", "7");
	}

	@Test
	void case2() {
		check("7 4\n" + "-3 10 5 -2 8 1 6", "13");
	}

	@Test
	void case3() {
		check("12 5\n" + "100 -50 200 150 -100 300 50 -200 250 0 -150 400", "600");
	}
}
