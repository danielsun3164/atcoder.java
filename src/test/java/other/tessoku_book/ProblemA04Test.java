package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA04Test extends TestBase {

	@Test
	void case1() {
		check("13", "0000001101");
	}

	@Test
	void case2() {
		check("37", "0000100101");
	}

	@Test
	void case3() {
		check("1000", "1111101000");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A04");
	}
}
