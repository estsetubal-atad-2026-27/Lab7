package pt.estsetubal.atad.lab7;

public class DinnerBill {
    public static void main(String[] args) {
        // Passo 1 (dado): a conta e as fracoes pagas por A e B, em euros.
        Fraction total = new FractionImpl(126, 1);
        Fraction paidA = total.times(new FractionImpl(1, 2));
        Fraction paidB = total.times(new FractionImpl(1, 4));

        // TODO 1 (passo 2): total ja pago
        Fraction paid = paidA.plus(paidB);
        // TODO 2 (passo 3): quanto falta pagar
        Fraction left = total.plus(paid.negate());
        // TODO 3 (passo 4): quanto paga cada um dos amigos C e D
        Fraction each = left.times(new FractionImpl(1,2));

        // Passo 5 (dado): impressao dos resultados.
        System.out.println("Conta: " + total + " euros");
        System.out.println("A pagou: " + paidA + " euros");
        System.out.println("B pagou: " + paidB + " euros");
        System.out.println("Total pago: " + paid + " euros");
        System.out.println("Por pagar: " + left + " euros");
        System.out.println("C paga: " + each + " euros");
        System.out.println("D paga: " + each + " euros");
    }
}
