package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA68Test extends TestBase {

	@Test
	void case1() {
		check("6 7\n" + "1 2 5\n" + "1 4 4\n" + "2 3 4\n" + "2 5 7\n" + "3 6 3\n" + "4 5 3\n" + "5 6 5", "8");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A68");
	}
}
