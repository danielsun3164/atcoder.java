package abc.abc201_250.abc250;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemDTest extends TestBase {

	@Test
	void case1() {
		check("250", "2");
	}

	@Test
	void case2() {
		check("1", "0");
	}

	@Test
	void case3() {
		check("123456789012345", "226863");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc250/D");
	}
}
