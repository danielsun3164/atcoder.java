package abc.abc201_250.abc211;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemATest extends TestBase {

	ProblemATest() {
		TOLERANCE = 1E-5d;
	}

	@Test
	void case1() {
		check("130 100", 110.0d);
	}

	@Test
	void case2() {
		check("300 50", 133.3333333d);
	}

	@Test
	void case3() {
		check("123 123", 123.0d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc211/A");
	}
}
