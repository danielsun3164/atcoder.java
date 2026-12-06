package abc.abc201_250.abc249;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemCTest extends TestBase {

	@Test
	void case1() {
		check("4 2\n" + "abi\n" + "aef\n" + "bc\n" + "acg", "3");
	}

	@Test
	void case2() {
		check("2 2\n" + "a\n" + "b", "0");
	}

	@Test
	void case3() {
		check("5 2\n" + "abpqxyz\n" + "az\n" + "pq\n" + "bc\n" + "cy", "7");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("abc249/C");
	}
}
