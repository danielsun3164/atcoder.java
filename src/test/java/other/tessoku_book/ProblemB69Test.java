package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemB69Test extends TestBase {

	@Test
	void case1() {
		check("2 1\n" + "111111111111000000000000\n" + "000000000000111111111111", "No");
	}

	@Test
	void case2() {
		check("10 2\n" + "101001000011000100010111\n" + "000010011110110010100111\n" + "101110001110000011110111\n"
				+ "011011110100011110100011\n" + "000011001111111010110001\n" + "001010011010101010110100\n"
				+ "001010010111101101111010\n" + "110011111100010110111011\n" + "100010011100011101110001\n"
				+ "010110100101101111111011", "Yes");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/B69");
	}
}
