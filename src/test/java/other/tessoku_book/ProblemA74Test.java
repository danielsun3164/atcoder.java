package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA74Test extends TestBase {

	@Test
	void case1() {
		check("4\n" + "0 0 2 0\n" + "3 0 0 0\n" + "0 0 0 4\n" + "0 1 0 0", "5");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A74");
	}
}
