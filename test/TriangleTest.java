import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit test cases for Triangle classification program
 * Software Testing Methodologies - Lab Worksheet 1
 * BITS Pilani WILP
 */
public class TriangleTest {

    // ----------------------------------------------------------------
    // TC01-TC03: Equilateral Triangle
    // ----------------------------------------------------------------

    @Test
    public void testEquilateral_AllEqualSides() {
        assertEquals("Equilateral Triangle", Triangle.classifyTriangle(3, 3, 3));
    }

    @Test
    public void testEquilateral_LargeSides() {
        assertEquals("Equilateral Triangle", Triangle.classifyTriangle(1000, 1000, 1000));
    }

    @Test
    public void testEquilateral_MinimumSides() {
        assertEquals("Equilateral Triangle", Triangle.classifyTriangle(1, 1, 1));
    }

    // ----------------------------------------------------------------
    // TC04-TC09: Isosceles Triangle (each pair of equal sides)
    // ----------------------------------------------------------------

    @Test
    public void testIsosceles_AB_Equal() {
        assertEquals("Isosceles Triangle", Triangle.classifyTriangle(5, 5, 8));
    }

    @Test
    public void testIsosceles_BC_Equal() {
        assertEquals("Isosceles Triangle", Triangle.classifyTriangle(8, 5, 5));
    }

    @Test
    public void testIsosceles_AC_Equal() {
        assertEquals("Isosceles Triangle", Triangle.classifyTriangle(5, 8, 5));
    }

    @Test
    public void testIsosceles_SmallSides() {
        assertEquals("Isosceles Triangle", Triangle.classifyTriangle(2, 2, 3));
    }

    @Test
    public void testIsosceles_LargeScaleDifference() {
        assertEquals("Isosceles Triangle", Triangle.classifyTriangle(10, 10, 1));
    }

    @Test
    public void testIsosceles_RightIsosceles() {
        // 1,1,sqrt(2) is not int, so use 5,5,7 (close to right)
        assertEquals("Isosceles Triangle", Triangle.classifyTriangle(5, 5, 7));
    }

    // ----------------------------------------------------------------
    // TC10-TC14: Scalene Triangle
    // ----------------------------------------------------------------

    @Test
    public void testScalene_Basic() {
        assertEquals("Scalene Triangle", Triangle.classifyTriangle(3, 4, 5));
    }

    @Test
    public void testScalene_AllDifferent() {
        assertEquals("Scalene Triangle", Triangle.classifyTriangle(5, 7, 9));
    }

    @Test
    public void testScalene_RightAngled_345() {
        assertEquals("Scalene Triangle", Triangle.classifyTriangle(3, 4, 5));
    }

    @Test
    public void testScalene_RightAngled_51213() {
        assertEquals("Scalene Triangle", Triangle.classifyTriangle(5, 12, 13));
    }

    @Test
    public void testScalene_LargeSides() {
        assertEquals("Scalene Triangle", Triangle.classifyTriangle(100, 150, 200));
    }

    // ----------------------------------------------------------------
    // TC15-TC21: Invalid Triangle - triangle inequality violations
    // ----------------------------------------------------------------

    @Test
    public void testInvalid_SumEqualsThirdSide_AB() {
        // a + b = c (degenerate)
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(1, 2, 3));
    }

    @Test
    public void testInvalid_SumLessThanThirdSide_AB() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(1, 2, 4));
    }

    @Test
    public void testInvalid_SumEqualsThirdSide_BC() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(3, 1, 2));
    }

    @Test
    public void testInvalid_SumEqualsThirdSide_AC() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(2, 3, 1));
    }

    @Test
    public void testInvalid_AllOneSide() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(1, 1, 3));
    }

    @Test
    public void testInvalid_VeryLargeThirdSide() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(2, 3, 100));
    }

    @Test
    public void testInvalid_AllZeroBut_Still_Inequal() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(5, 1, 1));
    }

    // ----------------------------------------------------------------
    // TC22-TC27: Invalid Triangle - non-positive side lengths
    // ----------------------------------------------------------------

    @Test
    public void testInvalid_ZeroSideA() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(0, 3, 4));
    }

    @Test
    public void testInvalid_ZeroSideB() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(3, 0, 4));
    }

    @Test
    public void testInvalid_ZeroSideC() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(3, 4, 0));
    }

    @Test
    public void testInvalid_NegativeSideA() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(-1, 3, 4));
    }

    @Test
    public void testInvalid_NegativeSideB() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(3, -1, 4));
    }

    @Test
    public void testInvalid_NegativeSideC() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(3, 4, -1));
    }

    @Test
    public void testInvalid_AllNegative() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(-3, -4, -5));
    }

    @Test
    public void testInvalid_AllZero() {
        assertEquals("Invalid Triangle", Triangle.classifyTriangle(0, 0, 0));
    }
}
