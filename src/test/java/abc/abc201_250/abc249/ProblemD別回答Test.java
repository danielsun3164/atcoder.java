package abc.abc201_250.abc249;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemD別回答Test extends TestBase {

	@Test
	void case1() {
		check("3\n" + "6 2 3", "2");
	}

	@Test
	void case2() {
		check("1\n" + "2", "0");
	}

	@Test
	void case3() {
		check("10\n" + "1 3 2 4 6 8 2 2 3 7", "62");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc249/D");
	}
}
