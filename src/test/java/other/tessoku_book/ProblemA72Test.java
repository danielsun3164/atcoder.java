package other.tessoku_book;

import java.util.Collection;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import testbase.TestBase;

class ProblemA72Test extends TestBase {

	@Test
	void case1() {
		check("4 10 3\n" + "##...#.##.\n" + ".#....#...\n" + "##.####..#\n" + "#..######.", "37");
	}

	@TestFactory
	Collection<DynamicTest> external() {
		return checkExternal("tessoku-book/A72");
	}
}
