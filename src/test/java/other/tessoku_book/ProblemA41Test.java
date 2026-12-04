package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA41Test extends TestBase {

	@Test
	void case1() {
		check("7\n" + "BBRRRBB", "Yes");
	}

	@Test
	void case2() {
		check("5\n" + "RBRBR", "No");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A41");
	}
}
