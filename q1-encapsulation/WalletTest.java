// Name: Okyere Priscilla Oduraa Akosua
// Student ID: 22475793
// Question: 1 - Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Badu", "0557654321", "9876");

        System.out.println("Valid deposit: " + ama.deposit(1500));
        System.out.println("Invalid deposit: " + ama.deposit(-200));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(300, "1111"));
        System.out.println("Successful withdrawal: " + ama.withdraw(300, "1234"));
        System.out.println("Transfer: " + ama.transfer(kojo, 400, "1234"));
        System.out.println("Withdraw beyond balance: " + kojo.withdraw(3000, "9876"));

        MoMoWallet dailyTest = new MoMoWallet("Daily Test", "0200000001", "2222");
        dailyTest.deposit(6000);
        System.out.println("First withdrawal: " + dailyTest.withdraw(3000, "2222"));
        System.out.println("Withdrawal breaks daily limit: " +
                dailyTest.withdraw(2500, "2222"));

        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        try {
            new MoMoWallet("Invalid Phone", "123456789", "1111");
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid phone caught: " + error.getMessage());
        }

        System.out.println(ama);
        System.out.println(kojo);
    }
}
