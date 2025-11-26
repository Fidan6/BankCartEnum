import java.util.Scanner;

import static java.lang.constant.DirectMethodHandleDesc.Kind.VIRTUAL;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Zehmet olmazsa istifade etdiyiniz karti yazin ");
        System.out.println("1 - Debit \n 2 - Kredit \n 3 - Virtual \n 4 - Premium");
        CardType.handleInfo(CardType.CREDIT);
        CardType.handleInfo(CardType.DEBIT);
        CardType.handleInfo(CardType.VIRTUAL);
    }

}

