package abc.abc151_200.abc184;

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
		check("99 99 99", 1.0d);
	}

	@Test
	void case2() {
		check("98 99 99", 1.331081081d);
	}

	@Test
	void case3() {
		check("0 0 1", 99.0d);
	}

	@Test
	void case4() {
		check("31 41 59", 91.835008202d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC184/D");
	}
}
