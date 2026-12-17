package abc.abc151_200.abc193;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemATest extends TestBase {

	ProblemATest() {
		TOLERANCE = 1E-2d;
	}

	@Test
	void case1() {
		check("100 80", 20.0d);
	}

	@Test
	void case2() {
		check("7 6", 14.285714285714285714d);
	}

	@Test
	void case3() {
		check("99999 99998", 0.00100001000010000100d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC193/A");
	}
}
