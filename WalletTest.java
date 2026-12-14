public class WalletTest {
    public static void main(String[] args) {
        MomoWallet wallet1 = new MomoWallet("Ama Mensah", "0241234567", "1234");
        MomoWallet wallet2 = new MomoWallet("Kwame Boateng", "0559876543", "4321");

        System.out.println("Initial Wallets:");
        System.out.println("  " + wallet1 + " | Txns: " + wallet1.getTransactionCount());
        System.out.println("  " + wallet2 + " | Txns: " + wallet2.getTransactionCount());
        System.out.println();

        
        boolean depValid = wallet1.deposit(6000.0);
        System.out.println("Valid deposit (6000.0 into wallet1): " + depValid + " -> Balance: " + wallet1.getBalance());

        
        boolean depInvalid = wallet1.deposit(-200.0);
        System.out.println("Invalid deposit (-200.0 into wallet1): " + depInvalid + " -> Balance: " + wallet1.getBalance());
        System.out.println();

        
        boolean wrongPinWithdraw = wallet1.withdraw(500.0, "9999");
        System.out.println("Withdraw 500.0 with wrong PIN: " + wrongPinWithdraw + " -> Balance: " + wallet1.getBalance());

        
        boolean okWithdraw = wallet1.withdraw(1000.0, "1234");
        System.out.println("Withdraw 1000.0 with valid PIN: " + okWithdraw + " -> Balance: " + wallet1.getBalance());
        System.out.println();

        
        boolean transferOk = wallet1.transfer(wallet2, 500.0, "1234");
        boolean selfTransfer = wallet1.transfer(wallet1, 100.0, "1234");
        System.out.println("Transfer 500.0 (wallet1 -> wallet2): " + transferOk);
        System.out.println("Self-transfer rejected (wallet1 -> wallet1): " + selfTransfer);
        System.out.println("  wallet1 balance: " + wallet1.getBalance() + " | wallet2 balance: " + wallet2.getBalance());
        System.out.println();

        
        boolean overBalance = wallet2.withdraw(1000.0, "4321");
        System.out.println("Withdraw 1000.0 from wallet2 (balance " + wallet2.getBalance() + "): " + overBalance);

        boolean overDailyLimit = wallet1.withdraw(4000.0, "1234");
        System.out.println("Withdraw 4000.0 from wallet1 (withdrawnToday=1500, limit=5000): " + overDailyLimit);
        System.out.println();

       
        boolean badPinChange = wallet2.changePin("0000", "5678");
        boolean badNewPin = wallet2.changePin("4321", "12a4");
        boolean goodPinChange = wallet2.changePin("4321", "5678");
        System.out.println("PIN change with wrong old PIN: " + badPinChange);
        System.out.println("PIN change with invalid new PIN: " + badNewPin);
        System.out.println("PIN change with valid old/new PIN: " + goodPinChange);
        System.out.println("Withdraw with new PIN (5678): " + wallet2.withdraw(200.0, "5678"));
        System.out.println();

        
        try {
            new MomoWallet("Kofi Owusu", "1241234567", "1111");
            System.out.println("ERROR: Invalid phone number was not caught.");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception for invalid phone: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Final Wallets:");
        System.out.println("  " + wallet1 + " | Txns: " + wallet1.getTransactionCount());
        System.out.println("  " + wallet2 + " | Txns: " + wallet2.getTransactionCount());
    }
}