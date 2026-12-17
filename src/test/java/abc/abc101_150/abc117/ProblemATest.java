package abc.abc101_150.abc117;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemATest extends TestBase {

	ProblemATest() {
		TOLERANCE = 1E-3d;
	}

	@Test
	void case1() {
		check("8 3", 2.6666666667d);
	}

	@Test
	void case2() {
		check("99 1", 99.0d);
	}

	@Test
	void case3() {
		check("1 100", 0.01d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC117/A");
	}
}
