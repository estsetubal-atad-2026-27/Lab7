package pt.estsetubal.atad.lab7;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * ATAD 2026/27 - Laboratorio 7
 *
 * Testes fornecidos. NAO ALTERAR.
 *
 * Os testes sao a especificacao executavel do contrato. Se um teste falhar,
 * corrige a implementacao; se acreditares que o teste está errado, explica
 * porquê no notas.md.
 */
class FractionTest {

    // ---------------------------------------------------------------
    // Parte 3: forma canónica e representação textual
    // ---------------------------------------------------------------

    @Nested
    class Parte3 {
        @Test
        void normalizesCommonFactors() {
            FractionImpl f = new FractionImpl(2, 4);
            assertEquals(1, f.getNumerator());
            assertEquals(2, f.getDenominator());
        }

        @Test
        void movesTheSignToTheNumerator() {
            FractionImpl a = new FractionImpl(-2, 4);
            assertEquals(-1, a.getNumerator());
            assertEquals(2, a.getDenominator());

            FractionImpl b = new FractionImpl(2, -4);
            assertEquals(-1, b.getNumerator());
            assertEquals(2, b.getDenominator());

            FractionImpl c = new FractionImpl(-2, -4);
            assertEquals(1, c.getNumerator());
            assertEquals(2, c.getDenominator());
        }

        @Test
        void reducesWholeNumbers() {
            FractionImpl f = new FractionImpl(6, 3);
            assertEquals(2, f.getNumerator());
            assertEquals(1, f.getDenominator());
        }

        @Test
        void zeroIsAlwaysZeroOverOne() {
            FractionImpl a = new FractionImpl(0, 5);
            FractionImpl b = new FractionImpl(0, -5);

            assertEquals(0, a.getNumerator());
            assertEquals(1, a.getDenominator());
            assertEquals(0, b.getNumerator());
            assertEquals(1, b.getDenominator());
        }

        @Test
        void rejectsAZeroDenominator() {
            assertThrows(IllegalArgumentException.class, () -> new FractionImpl(1, 0));
        }

        @Test
        void invariantHoldsForAGridOfValues() {
            for (int n = -20; n <= 20; n++) {
                for (int d = -20; d <= 20; d++) {
                    if (d == 0) {
                        continue;
                    }
                    FractionImpl f = new FractionImpl(n, d);
                    String label = n + "/" + d;

                    assertTrue(f.getDenominator() > 0, label);
                    if (f.getNumerator() == 0) {
                        assertEquals(1, f.getDenominator(), label);
                    } else {
                        assertEquals(1, gcd(Math.abs(f.getNumerator()), f.getDenominator()), label);
                    }

                    assertEquals((long) n * f.getDenominator(),
                            (long) f.getNumerator() * d,
                            label);
                }
            }
        }

        @Test
        void toStringAlwaysShowsTheDenominator() {
            assertEquals("1/2", new FractionImpl(1, 2).toString());
            assertEquals("-3/4", new FractionImpl(-3, 4).toString());
            assertEquals("0/1", new FractionImpl(0, 5).toString());
            assertEquals("2/1", new FractionImpl(6, 3).toString());

            assertEquals("-1/2", new FractionImpl(1, -2).toString());
            assertEquals("1/2", new FractionImpl(-1, -2).toString());
            assertEquals("-1/2", new FractionImpl(2, -4).toString());
            assertEquals("0/1", new FractionImpl(0, -5).toString());
            assertEquals("2/1", new FractionImpl(-6, -3).toString());

            assertEquals("1/1", new FractionImpl(1, 1).toString());
            assertEquals("1/1", new FractionImpl(4, 4).toString());
        }

    }

    // ---------------------------------------------------------------
    // Parte 4: aritmetica - comente "//@Disabled(...) para ativar os testes
    // ---------------------------------------------------------------

    @Disabled("Desabilitados até implementar a Parte 4")
    @Nested
    class Parte4 {
        @Test
        void plusUsesACommonDenominator() {
            FractionImpl a = new FractionImpl(1, 2);
            FractionImpl b = new FractionImpl(1, 3);
            Fraction s = a.plus(b);
            assertEquals(5, s.getNumerator());
            assertEquals(6, s.getDenominator());
            assertNotSame(a, s);
            assertNotSame(b, s);
        }

        @Test
        void plusCanProduceAWholeNumber() {
            Fraction s = new FractionImpl(1, 2).plus(new FractionImpl(1, 2));
            assertEquals(1, s.getNumerator());
            assertEquals(1, s.getDenominator());
        }

        @Test
        void plusNormalizesTheResult() {
            Fraction s = new FractionImpl(2, 3).plus(new FractionImpl(1, 6));
            assertEquals(5, s.getNumerator());
            assertEquals(6, s.getDenominator());
        }

        @Test
        void plusHandlesZero() {
            Fraction zero = new FractionImpl(0, 5);
            Fraction half = new FractionImpl(1, 2);

            Fraction left = zero.plus(half);
            assertEquals(1, left.getNumerator());
            assertEquals(2, left.getDenominator());

            Fraction right = half.plus(zero);
            assertEquals(1, right.getNumerator());
            assertEquals(2, right.getDenominator());

            Fraction both = zero.plus(new FractionImpl(0, 7));
            assertEquals(0, both.getNumerator());
            assertEquals(1, both.getDenominator());

            Fraction cancel = half.plus(new FractionImpl(-1, 2));
            assertEquals(0, cancel.getNumerator());
            assertEquals(1, cancel.getDenominator());
        }

        @Test
        void timesMultipliesNumeratorAndDenominator() {
            FractionImpl a = new FractionImpl(1, 2);
            FractionImpl b = new FractionImpl(1, 3);
            Fraction p = a.times(b);
            assertEquals(1, p.getNumerator());
            assertEquals(6, p.getDenominator());
            assertNotSame(a, p);
            assertNotSame(b, p);
        }

        @Test
        void timesNormalizesTheResult() {
            Fraction p = new FractionImpl(2, 3).times(new FractionImpl(3, 4));
            assertEquals(1, p.getNumerator());
            assertEquals(2, p.getDenominator());
        }

        @Test
        void timesKeepsTheSign() {
            Fraction p = new FractionImpl(-1, 2).times(new FractionImpl(1, 3));
            assertEquals(-1, p.getNumerator());
            assertEquals(6, p.getDenominator());
        }

        @Test
        void timesHandlesZero() {
            Fraction zero = new FractionImpl(0, 5);
            Fraction half = new FractionImpl(1, 2);

            Fraction left = zero.times(half);
            assertEquals(0, left.getNumerator());
            assertEquals(1, left.getDenominator());

            Fraction right = half.times(zero);
            assertEquals(0, right.getNumerator());
            assertEquals(1, right.getDenominator());

            Fraction both = zero.times(new FractionImpl(0, 7));
            assertEquals(0, both.getNumerator());
            assertEquals(1, both.getDenominator());
        }

        @Test
        void negateChangesOnlyTheSign() {
            FractionImpl a = new FractionImpl(1, 2);
            Fraction n = a.negate();
            assertEquals(-1, n.getNumerator());
            assertEquals(2, n.getDenominator());
            assertNotSame(a, n);

            FractionImpl b = new FractionImpl(-3, 4);
            Fraction m = b.negate();
            assertEquals(3, m.getNumerator());
            assertEquals(4, m.getDenominator());
            assertNotSame(b, m);
        }

        @Test
        void negateOfZeroIsZero() {
            FractionImpl a = new FractionImpl(0, 7);
            Fraction n = a.negate();
            assertEquals(0, n.getNumerator());
            assertEquals(1, n.getDenominator());
            assertNotSame(a, n);
        }

        @Test
        void operationsDoNotMutateTheirOperands() {
            FractionImpl a = new FractionImpl(1, 2);
            FractionImpl b = new FractionImpl(1, 3);

            Fraction sum = a.plus(b);
            Fraction product = a.times(b);
            Fraction negative = a.negate();

            assertNotNull(sum);
            assertNotNull(product);
            assertNotNull(negative);

            assertEquals(1, a.getNumerator());
            assertEquals(2, a.getDenominator());
            assertEquals(1, b.getNumerator());
            assertEquals(3, b.getDenominator());
        }

        @Test
        void operationsRejectNullOther() {
            FractionImpl f = new FractionImpl(1, 2);

            assertThrows(NullPointerException.class, () -> f.plus(null));
            assertThrows(NullPointerException.class, () -> f.times(null));
        }
    }


    // ---------------------------------------------------------------
    // Parte 5: comparacao e igualdade
    // ---------------------------------------------------------------

    @Disabled("Desabilitados até implementar a Parte 5")
    @Nested
    class Parte5 {

        @Test
        void operationsRejectNullOther_2() {
            FractionImpl f = new FractionImpl(1, 2);

            assertThrows(NullPointerException.class, () -> f.isLessThan(null));
        }

        @Test
        void isLessThanComparesByCrossMultiplication() {
            assertTrue(new FractionImpl(1, 3).isLessThan(new FractionImpl(1, 2)));
            assertFalse(new FractionImpl(1, 2).isLessThan(new FractionImpl(1, 3)));
            assertFalse(new FractionImpl(1, 2).isLessThan(new FractionImpl(1, 2)));
            assertTrue(new FractionImpl(-1, 2).isLessThan(new FractionImpl(1, 3)));
        }

        @Test
        void equalsComparesValuesNotReferences() {
            assertEquals(new FractionImpl(1, 2), new FractionImpl(2, 4));
            assertNotEquals(new FractionImpl(1, 2), new FractionImpl(2, 3));
            assertNotEquals(new FractionImpl(1, 2), null);
            assertNotEquals(new FractionImpl(1, 2), "1/2");
        }

        @Test
        void equalFractionsHaveTheSameHashCode() {
            int a = new FractionImpl(1, 2).hashCode();
            int b = new FractionImpl(4, 8).hashCode();

            assertEquals(a, b);
        }

        @Test
        void hashCodeUsesTheCanonicalFields() {
            assertEquals(33, new FractionImpl(1, 2).hashCode());   // 31*1 + 2
            assertEquals(33, new FractionImpl(2, 4).hashCode());   // canonical 1/2
            assertEquals(-89, new FractionImpl(-3, 4).hashCode()); // 31*(-3) + 4
            assertEquals(1, new FractionImpl(0, 5).hashCode());    // canonical 0/1
            assertEquals(63, new FractionImpl(6, 3).hashCode());   // canonical 2/1
            assertEquals(-29, new FractionImpl(2, -4).hashCode()); // canonical -1/2
            assertEquals(33, new FractionImpl(-2, -4).hashCode()); // canonical 1/2
        }
    }

    // ---------------------------------------------------------------

    private static int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }
}
