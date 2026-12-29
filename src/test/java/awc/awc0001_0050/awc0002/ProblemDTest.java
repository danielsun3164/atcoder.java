package awc.awc0001_0050.awc0002;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemDTest extends TestBase {

	@Test
	void case1() {
		check("3 3\n" + "10 20 30\n" + "15 25 35", "3");
	}

	@Test
	void case2() {
		check("5 3\n" + "100 200 300 400 500\n" + "150 250 450", "3");
	}

	@Test
	void case3() {
		check("7 10\n" + "50 120 80 200 350 500 1000\n" + "40 60 100 100 150 200 300 400 600 1500", "7");
	}
}
