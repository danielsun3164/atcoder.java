package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB23別回答Test extends TestBase {

	/** 誤差 */
	private static final double TOLERANCE = 1E-3d;

	@Test
	void case1() {
		checkResultIsAbout("4\n" + "0 0\n" + "0 1\n" + "1 0\n" + "1 1", 4.0d, TOLERANCE);
	}

	@Test
	void case2() {
		checkResultIsAbout("7\n" + "2 5\n" + "2 3\n" + "4 1\n" + "1 1\n" + "7 2\n" + "5 3\n" + "6 5", 18.870481592668d,
				TOLERANCE);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B23", TOLERANCE);
	}
}
