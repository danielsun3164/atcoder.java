package arc.arc001_050.arc001;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemBTest extends TestBase {

	@Test
	void case1() {
		check("7 34", "5");
	}

	@Test
	void case2() {
		check("19 28", "2");
	}

	@Test
	void case3() {
		check("10 10", "0");
	}
}
