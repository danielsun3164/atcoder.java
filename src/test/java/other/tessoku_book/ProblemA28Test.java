package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA28Test extends TestBase {

	@Test
	void case1() {
		check("4\n" + "+ 57\n" + "+ 43\n" + "* 100\n" + "- 1", "57" + LF + "100" + LF + "0" + LF + "9999");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A28");
	}
}
