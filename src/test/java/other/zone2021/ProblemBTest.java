package other.zone2021;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemBTest extends TestBase {

	ProblemBTest() {
		TOLERANCE = 1E-3d;
	}

	@Test
	void case1() {
		check("1 10 10\n" + "3 5", 2.857142857142857d);
	}

	@Test
	void case2() {
		check("1 10 10\n" + "3 2", 0.0d);
	}

	@Test
	void case3() {
		check("5 896 483\n" + "228 59\n" + "529 310\n" + "339 60\n" + "78 266\n" + "659 391", 245.3080684596577d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("ZONe2021/B");
	}
}
