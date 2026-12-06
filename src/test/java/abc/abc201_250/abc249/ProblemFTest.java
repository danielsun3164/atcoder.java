package abc.abc201_250.abc249;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemFTest extends TestBase {

	@Test
	void case1() {
		check("5 1\n" + "2 4\n" + "2 -3\n" + "1 2\n" + "2 1\n" + "2 -3", "3");
	}

	@Test
	void case2() {
		check("1 0\n" + "2 -1000000000", "-1000000000");
	}

	@Test
	void case3() {
		check("10 3\n" + "2 3\n" + "2 -1\n" + "1 4\n" + "2 -1\n" + "2 5\n" + "2 -9\n" + "2 2\n" + "1 -6\n" + "2 5\n"
				+ "2 -3", "15");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc249/F");
	}
}
