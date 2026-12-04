package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB21Test extends TestBase {

	@Test
	void case1() {
		check("11\n" + "programming", "4");
	}

	@Test
	void case2() {
		check("7\n" + "abcdcba", "7");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B21");
	}
}
