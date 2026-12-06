package arc.arc001_050.arc001;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemATest extends TestBase {

	@Test
	void case1() {
		check("9\n" + "131142143", "4 1");
	}

	@Test
	void case2() {
		check("20\n" + "12341234123412341234", "5 5");
	}

	@Test
	void case3() {
		check("4\n" + "1111", "4 0");
	}
}
