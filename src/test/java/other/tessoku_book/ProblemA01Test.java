package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA01Test extends TestBase {

	@Test
	void case1() {
		check("2", "4");
	}

	@Test
	void case2() {
		check("8", "64");
	}

	@Test
	void case3() {
		check("100", "10000");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A01");
	}
}
