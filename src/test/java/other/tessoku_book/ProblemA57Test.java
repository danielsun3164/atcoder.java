package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA57Test extends TestBase {

	@Test
	void case1() {
		check("7 4\n" + "2 4 1 7 6 5 3\n" + "1 1\n" + "1 5\n" + "2 13\n" + "5 999999999",
				"2" + LF + "1" + LF + "3" + LF + "6");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A57");
	}
}
