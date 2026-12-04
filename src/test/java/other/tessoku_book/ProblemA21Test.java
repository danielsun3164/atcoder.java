package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA21Test extends TestBase {

	@Test
	void case1() {
		check("4\n" + "4 20\n" + "3 30\n" + "2 40\n" + "1 10", "60");
	}

	@Test
	void case2() {
		check("8\n" + "8 100\n" + "7 100\n" + "6 100\n" + "5 100\n" + "4 100\n" + "3 100\n" + "2 100\n" + "1 100",
				"400");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A21");
	}
}
