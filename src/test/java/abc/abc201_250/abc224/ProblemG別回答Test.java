package abc.abc201_250.abc224;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemG別回答Test extends TestBase {

	ProblemG別回答Test() {
		TOLERANCE = 1E-5;
	}

	@Test
	void case1() {
		check("5 2 4 10 4", 15.0d);
	}

	@Test
	void case2() {
		check("10 6 6 1 2", 0.0d);
	}

	@Test
	void case3() {
		check("1000000000 1000000000 1 1000000000 1000000000", 1000000000000000000.0d);
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc224/G別回答");
	}
}
