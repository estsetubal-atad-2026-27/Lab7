package pt.estsetubal.atad.lab7;

/**
 * ATAD 2026/27 - Laboratorio 7
 *
 * Cliente de demonstracao. NAO ALTERAR.
 *
 * Usa apenas o contrato Fraction. So a linha do `new` nomeia a implementacao.
 */
public class Main {

    public static void main(String[] args) {
        Fraction a = new FractionImpl(2, 4);
        Fraction b = new FractionImpl(1, 3);
        Fraction c = new FractionImpl(3, 6);

        System.out.println("a = " + a);         // 1/2
        System.out.println("b = " + b);         // 1/3
        System.out.println("c = " + c);         // 1/2

        System.out.println(a.plus(b));         // 5/6
        System.out.println(a.times(b));        // 1/6
        System.out.println(a.negate());        // -1/2

        System.out.println(a.isLessThan(b));   // false
        System.out.println(b.isLessThan(a));   // true
        System.out.println(a.isLessThan(c));   // false
    }

}
