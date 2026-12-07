package pt.estsetubal.atad.lab7;

///**
// * ATAD 2026/27 - Laboratorio 7
// *
// * Implementation of Fraction with two int fields, always in canonical form.
// *
// * <p>TODO: documenta o custo das operacoes (na classe, nao na interface).
// *
// * A implementar: o construtor (normalizacao), plus, times, negate,
// * isLessThan, equals, hashCode e toString.
// *
// * O gcd esta implementado. Le o Javadoc de Fraction.java antes de comecar.
// */
public class FractionImpl implements Fraction {

    private final int num;
    private final int den;

    /**
     * Creates the fraction num/den in canonical form.
     *
     * @param num numerator
     * @param den denominator; must not be zero
     * @throws IllegalArgumentException if {@code den == 0}
     */
    public FractionImpl(int num, int den) {
        // TODO: 1) rejeitar den == 0 com IllegalArgumentException;
        //       2) passar o sinal para o numerador;
        //       3) dividir num e den por gcd(|num|, den).
        this.num = num;
        this.den = den;
    }

    @Override
    public int getNumerator() {
        return num;
    }

    @Override
    public int getDenominator() {
        return den;
    }

    @Override
    public Fraction plus(Fraction other) {
        // TODO: usa a fórmula de adição de frações do enunciado
        return null;
    }

    @Override
    public Fraction times(Fraction other) {
        // TODO
        return null;
    }

    @Override
    public Fraction negate() {
        // TODO
        return null;
    }

    @Override
    public boolean isLessThan(Fraction other) {
        // TODO: usa multiplicacao cruzada do enunciado
        return false;
    }

    @Override
    public boolean equals(Object other) {
        // TODO
        return false;
    }

    @Override
    public int hashCode() {
        // TODO
        return 0;
    }

    @Override
    public String toString() {
        // TODO
        return "??";
    }

    /**
     * Greatest common divisor of a and b, both non-negative.
     *
     * <p>Note: the recursive version presented in class (using the name
     * {@code mdc}) is equivalent:
     *
     * <pre>{@code
     * static int mdc(int a, int b) {
     *     if (b == 0) {
     *         return a;
     *     }
     *     return mdc(b, a % b);
     * }
     * }</pre>
     *
     * <p>The iterative implementation below computes the same value.
     */
    private static int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }
}