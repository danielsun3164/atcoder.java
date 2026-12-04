package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA27Test extends TestBase {

	@Test
	void case1() {
		check("33 88", "11");
	}

	@Test
	void case2() {
		check("123 777", "3");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A27");
	}
}
