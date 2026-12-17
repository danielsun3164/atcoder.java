package abc.abc201_250.abc231;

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
		check("1000", 10.0d);
	}

	@Test
	void case2() {
		check("50", 0.5d);
	}

	@Test
	void case3() {
		check("3141", 31.41d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc231/A");
	}
}
