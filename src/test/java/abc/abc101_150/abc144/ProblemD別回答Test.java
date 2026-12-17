package abc.abc101_150.abc144;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemD別回答Test extends TestBase {

	ProblemD別回答Test() {
		TOLERANCE = 1E-6d;
	}

	@Test
	void case1() {
		check("2 2 4", 45.0d);
	}

	@Test
	void case2() {
		check("12 21 10", 89.7834636934d);
	}

	@Test
	void case3() {
		check("3 1 8", 4.2363947991d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC144/D");
	}
}
