package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA58Test extends TestBase {

	@Test
	void case1() {
		check("8 4\n" + "1 3 16\n" + "2 4 7\n" + "1 5 13\n" + "2 4 7", "0" + LF + "13");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A58");
	}
}
