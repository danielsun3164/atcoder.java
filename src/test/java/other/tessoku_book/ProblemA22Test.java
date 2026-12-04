package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA22Test extends TestBase {

	@Test
	void case1() {
		check("7\n" + "2 4 4 7 6 7\n" + "3 5 6 7 7 7", "500");
	}

	@Test
	void case2() {
		check("2\n" + "2\n" + "2", "150");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A22");
	}
}
