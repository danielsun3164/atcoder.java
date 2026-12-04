package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB41Test extends TestBase {

	@Test
	void case1() {
		check("5 2", "3" + LF + "1 2" + LF + "3 2" + LF + "5 2");
	}

	@Test
	void case2() {
		check("1 1", "0");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B41");
	}
}
