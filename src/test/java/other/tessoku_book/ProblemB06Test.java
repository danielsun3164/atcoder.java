package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB06Test extends TestBase {

	@Test
	void case1() {
		check("7\n" + "0 1 1 0 1 0 0\n" + "3\n" + "2 5\n" + "2 7\n" + "5 7", "win" + LF + "draw" + LF + "lose");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B06");
	}
}
