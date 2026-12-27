package abc.abc201_250.abc250;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemG別回答1Test extends TestBase {

	@Test
	void case1() {
		check("5\n" + "10000 1000 100 10 1", "0");
	}

	@Test
	void case2() {
		check("15\n" + "300 1 4000 1 50000 900000000 20 600000 50000 300 50000 80000000 900000000 7000000 900000000",
				"2787595378");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc250/G");
	}
}
