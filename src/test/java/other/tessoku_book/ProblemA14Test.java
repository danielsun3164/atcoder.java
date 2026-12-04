package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA14Test extends TestBase {

	@Test
	void case1() {
		check("3 50\n" + "3 9 17\n" + "4 7 9\n" + "10 20 30\n" + "1 2 3", "Yes");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A14");
	}
}
