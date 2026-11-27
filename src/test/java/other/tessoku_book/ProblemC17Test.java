package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemC17Test extends TestBase {

	@Test
	void case1() {
		check("6\n" + "A kyopuro\n" + "A tessoku\n" + "B book\n" + "D\n" + "C\n" + "D", "kyopuro" + LF + "book");
	}

	@Test
	void case2() {
		check("15\n" + "B prefixsum\n" + "B binsearch\n" + "A dp\n" + "B math\n" + "C\n" + "D\n" + "C\n" + "D\n"
				+ "B heuristics\n" + "B ds\n" + "B graph\n" + "C\n" + "D\n" + "C\n" + "D",
				"binsearch" + LF + "math" + LF + "heuristics" + LF + "graph");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/C17");
	}
}
