package exception;
import java.util.*;

class InvalidAmount extends Exception {
    InvalidAmount(String str) {
        super(str);
    }
}

public class BankAccount {

    static int totalAmount = 100000;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter amount to withdraw:");
        int withdrawl = sc.nextInt();

        try {
            withdrawl(withdrawl);
        } catch (InvalidAmount e) {
            System.out.println(e.getMessage());
        }

    }

    public static void withdrawl(int withdrawl) throws InvalidAmount {

        if (withdrawl <= totalAmount) {
            totalAmount = totalAmount - withdrawl;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: " + totalAmount);
        } else {
            throw new InvalidAmount("Not possible to withdraw this amount");
        }
    }
}
