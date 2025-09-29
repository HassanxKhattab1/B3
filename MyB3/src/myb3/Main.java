import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Blockchain myBlockchain = new Blockchain();

        System.out.println("\nAdding transactions...");
        myBlockchain.addTransaction("Alice sends 10 BTC to Bob");
        myBlockchain.addTransaction("Bob sends 5 BTC to Charlie");

        System.out.println("\nMining block 1 with pending transactions...");
        myBlockchain.minePendingTransactions();

        System.out.println("\nAdding more transactions...");
        myBlockchain.addTransaction("Charlie sends 2 BTC to Alice");
        myBlockchain.addTransaction("Bob sends 3 BTC to David");

        System.out.println("\nMining block 2 with pending transactions...");
        myBlockchain.minePendingTransactions();

        System.out.println("\nBlockchain is Valid: " + myBlockchain.isChainValid());

        myBlockchain.blocksExplorer();

        // Simulate tampering
        // Block tamperedBlock = myBlockchain.getBlock(1);
        // if (tamperedBlock != null) {
        //     tamperedBlock.data = "Tampered Data"; // This won't work directly as 'data' is removed
        //     System.out.println("\nBlockchain is Valid after tampering: " + myBlockchain.isChainValid());
        // }
    }
}

