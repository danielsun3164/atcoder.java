package arc.arc001_050.arc001;

import org.junit.jupiter.api.Test;

import testbase.TestBase;

class ProblemDTest extends TestBase {

	/** 誤差 */
	private static final double TOLERANCE = 1E-9d;

	@Test
	void case1() {
		checkResultIsAbout(
				"7\n" + "3 3\n" + "2 5\n" + "4 6\n" + "2 3\n" + "3 6\n" + "3 4\n" + "4 6\n" + "2 5\n" + "1 5",
				8.22677276241436d, TOLERANCE);
	}

	@Test
	void case2() {
		checkResultIsAbout("5\n" + "3 3\n" + "0 5\n" + "0 5\n" + "0 5\n" + "0 5\n" + "0 5\n" + "0 5", 5.0d, TOLERANCE);
	}
}
