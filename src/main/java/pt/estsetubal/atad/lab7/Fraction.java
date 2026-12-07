package pt.estsetubal.atad.lab7;

/**
 * A rational number, always in canonical form.
 *
 * <p>Canonical form: the denominator is positive (the sign is carried by the
 * numerator), the numerator and the denominator have no common divisor other
 * than 1 (the fraction is irreducible), and zero is 0/1.
 *
 * <p>Fractions are immutable values: the value denoted by a fraction never
 * changes after construction. The arithmetic operations return a new
 * fraction; they never modify or return the receiver or an operand.
 *
 * <p><b>Object methods.</b> The methods inherited from {@link Object} are
 * part of this contract:
 * <ul>
 *   <li>{@link Object#equals(Object) equals} — <b>value equality</b>: two
 *       fractions are equal when they denote the same rational number,
 *       whatever the representation or implementation. Equality is
 *       reflexive, symmetric, transitive and consistent;
 *       {@code a.equals(null)} is false, and an object that is not a
 *       {@code Fraction} is never equal to one.</li>
 *   <li>{@link Object#hashCode() hashCode} — consistent with {@code equals}:
 *       fractions that are equal have the same hash code, whatever the
 *       representation or implementation. The required hash code is
 *       {@code 31 * getNumerator() + getDenominator()}; because equal
 *       fractions have identical canonical fields, the formula is
 *       consistent with {@code equals}.</li>
 *   <li>{@link Object#toString() toString} — the textual form
 *       {@code num/den}, always with a denominator (for example,
 *       {@code 1/2}, {@code -3/4}, {@code 0/1} and {@code 5/1}).</li>
 * </ul>
 */
public interface Fraction {

    /**
     * Returns the numerator.
     *
     * @return the numerator; negative when the fraction is negative
     */
    int getNumerator();

    /**
     * Returns the denominator.
     *
     * @return the denominator; always positive
     */
    int getDenominator();

    /**
     * Returns the sum of this fraction and {@code other}.
     *
     * @param other the fraction to add
     * @return a new fraction representing the sum of this fraction and
     *         {@code other}
     * @throws NullPointerException if {@code other} is {@code null}
     */
    Fraction plus(Fraction other);

    /**
     * Returns the product of this fraction and {@code other}.
     *
     * @param other the fraction to multiply by
     * @return a new fraction representing the product of this fraction and
     *         {@code other}
     * @throws NullPointerException if {@code other} is {@code null}
     */
    Fraction times(Fraction other);

    /**
     * Returns the symmetric fraction, {@code -num/den}.
     *
     * @return a new fraction representing the symmetric fraction
     */
    Fraction negate();

    /**
     * Returns whether this fraction is strictly less than {@code other}.
     *
     * @param other the fraction to compare with
     * @return {@code true} if this fraction is strictly less than
     *         {@code other}; {@code false} otherwise
     * @throws NullPointerException if {@code other} is {@code null}
     */
    boolean isLessThan(Fraction other);
}
