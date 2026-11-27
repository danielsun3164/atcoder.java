package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemC11Test extends TestBase {

	@Test
	void case1() {
		check("4 10\n" + "1000000 700000 300000 180000", "5 3 1 1");
	}

	@Test
	void case2() {
		check("2 3\n" + "6000 3000", "2 1");
	}

	@Test
	void case3() {
		check("15 50\n"
				+ "18256245 7845995 6771945 6181431 3618432 3159625 2319156 1768385 1258501 1253872 193724 148020 109045 77861 65107",
				"18 8 7 6 3 3 2 1 1 1 0 0 0 0 0");
	}

	@Test
	void case4() {
		check("2 1\n" + "900000000 100000000", "1 0");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/C11");
	}
}
