package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA03Test extends TestBase {

	@Test
	void case1() {
		check("3 100\n" + "17 57 99\n" + "10 36 53", "No");
	}

	@Test
	void case2() {
		check("5 53\n" + "10 20 30 40 50\n" + "1 2 3 4 5", "Yes");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A03");
	}
}
