package abc.abc101_150.abc126;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemCTest extends TestBase {

	ProblemCTest() {
		TOLERANCE = 1E-9d;
	}

	@Test
	void case1() {
		check("3 10", 0.145833333333d);
	}

	@Test
	void case2() {
		check("100000 5", 0.999973749998d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC126/C");
	}
}
