package abc.abc151_200.abc154;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemDTest extends TestBase {

	ProblemDTest() {
		TOLERANCE = 1E-6d;
	}

	@Test
	void case1() {
		check("5 3\n" + "1 2 2 4 5", 7.0d);
	}

	@Test
	void case2() {
		check("4 1\n" + "6 6 6 6", 3.5d);
	}

	@Test
	void case3() {
		check("10 4\n" + "17 13 13 12 15 20 10 13 17 11", 32.0d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC154/D");
	}
}
