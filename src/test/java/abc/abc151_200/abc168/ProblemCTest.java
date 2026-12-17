package abc.abc151_200.abc168;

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
		check("3 4 9 0", 5.0d);
	}

	@Test
	void case2() {
		check("3 4 10 40", 4.56425719433005567605d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ABC168/C");
	}
}
