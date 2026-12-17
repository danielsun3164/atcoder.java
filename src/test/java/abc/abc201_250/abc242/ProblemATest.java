package abc.abc201_250.abc242;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemATest extends TestBase {

	ProblemATest() {
		TOLERANCE = 1E-6d;
	}

	@Test
	void case1() {
		check("30 500 20 103", 0.042553191489d);
	}

	@Test
	void case2() {
		check("50 500 100 1", 1.0d);
	}

	@Test
	void case3() {
		check("1 2 1 1000", 0.0d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc242/A");
	}
}
