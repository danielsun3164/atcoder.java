package abc.abc151_200.abc183;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemBTest extends TestBase {

	ProblemBTest() {
		TOLERANCE = 1E-6d;
	}

	@Test
	void case1() {
		check("1 1 7 2", 3.0d);
	}

	@Test
	void case2() {
		check("1 1 3 2", 1.6666666667d);
	}

	@Test
	void case3() {
		check("-9 99 -999 9999", -18.7058823529d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC183/B");
	}
}
