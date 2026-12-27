package abc.abc201_250.abc250;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemATest extends TestBase {

	@Test
	void case1() {
		check("3 4\n" + "2 2", "4");
	}

	@Test
	void case2() {
		check("3 4\n" + "1 3", "3");
	}

	@Test
	void case3() {
		check("3 4\n" + "3 4", "2");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc250/A");
	}
}
