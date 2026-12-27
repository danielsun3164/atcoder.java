package abc.abc201_250.abc250;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemFTest extends TestBase {

	@Test
	void case1() {
		check("5\n" + "3 0\n" + "2 3\n" + "-1 3\n" + "-3 1\n" + "-1 -1", "1");
	}

	@Test
	void case2() {
		check("4\n" + "400000000 400000000\n" + "-400000000 400000000\n" + "-400000000 -400000000\n"
				+ "400000000 -400000000", "1280000000000000000");
	}

	@Test
	void case3() {
		check("6\n" + "-816 222\n" + "-801 -757\n" + "-165 -411\n" + "733 131\n" + "835 711\n" + "-374 979", "157889");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc250/F");
	}
}
