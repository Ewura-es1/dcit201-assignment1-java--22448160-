public class WalletTest {

    public static void main (String[] args ){
        MoMoWallet wallet1 = new MoMoWallet(
                "Kwesi Ofori Nyarkoh",
                "0552634117",
                "6464"
        );
        MoMoWallet wallet2 = new MoMoWallet(
                "Diana Hamilton",
                "0247777777",
                "8888"
        );
        System.out.println("Valid deposit:" + wallet1.deposit(400000));
        System.out.println("Invalid deposit:" + wallet1.deposit(-100));
        System.out.println("Wrong PIN withdrawal:" + wallet1.withdraw(4000,"4646"));
        System.out.println("Successful withdrawal:" + wallet1.withdraw(4000,"6464"));
        System.out.println("Successful transfer:" + wallet1.transfer(wallet2,300,"6464"));
        System.out.println("Withdrawal above balance:" + wallet1.withdraw(500000,"6464"));
        System.out.println("Withdrawal above daily limit: " + wallet1.withdraw(7000,"6464"));
        System.out.println("PIN changed: " + wallet1.changePin("6464","5454"));

        try{
            MoMoWallet wallet3 = new MoMoWallet(
                    "Kusi",
                    "123345477777",
                    "1234"
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught:" + e.getMessage());
        }
        System.out.println("\nFinal wallet details:");

        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}
