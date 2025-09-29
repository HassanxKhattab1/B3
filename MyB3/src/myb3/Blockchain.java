import java.util.ArrayList;

public class Blockchain {
    public ArrayList<Block> blockchain;
    public int difficulty;
    public ArrayList<String> pendingTransactions;

    public Blockchain() {
        blockchain = new ArrayList<Block>();
        difficulty = 5;
        pendingTransactions = new ArrayList<String>();
        addGenesisBlock();
    }

    public void addGenesisBlock() {
        // Genesis block usually has no transactions or a special one
        ArrayList<String> genesisTransactions = new ArrayList<String>();
        genesisTransactions.add("Genesis Transaction");
        Block genesisBlock = new Block(0, genesisTransactions, "0");
        genesisBlock.mineBlock(difficulty);
        blockchain.add(genesisBlock);
    }

    public Block getLatestBlock() {
        return blockchain.get(blockchain.size() - 1);
    }

    public void minePendingTransactions() {
        if (pendingTransactions.isEmpty()) {
            System.out.println("No pending transactions to mine.");
            return;
        }
        Block newBlock = new Block(blockchain.size(), pendingTransactions, getLatestBlock().hash);
        newBlock.mineBlock(difficulty);
        blockchain.add(newBlock);
        pendingTransactions = new ArrayList<String>(); // Clear pending transactions after mining
        System.out.println("Block successfully mined with pending transactions!");
    }

    public void addTransaction(String transaction) {
        pendingTransactions.add(transaction);
        System.out.println("Transaction added to pending list: " + transaction);
    }

    public Boolean isChainValid() {
        Block currentBlock;
        Block previousBlock;
        String hashTarget = new String(new char[difficulty]).replace("\0", "0");

        for(int i=1; i < blockchain.size(); i++) {
            currentBlock = blockchain.get(i);
            previousBlock = blockchain.get(i-1);

            if(!currentBlock.hash.equals(currentBlock.calculateHash()) ){
                System.out.println("Current Hashes not equal");
                return false;
            }

            if(!previousBlock.hash.equals(currentBlock.previousHash)) {
                System.out.println("Previous Hashes not equal");
                return false;
            }
            if(!currentBlock.hash.substring( 0, difficulty).equals(hashTarget)) {
                System.out.println("This block hasn't been mined");
                return false;
            }
        }
        return true;
    }

    public Block getBlock(int index) {
        if (index >= 0 && index < blockchain.size()) {
            return blockchain.get(index);
        } else {
            System.out.println("Invalid block index.");
            return null;
        }
    }

    public void blocksExplorer() {
        System.out.println("\nBlockchain Explorer:");
        for (Block block : blockchain) {
            System.out.println("---------------------------------");
            System.out.println("Index: " + block.index);
            System.out.println("Timestamp: " + block.timestamp);
            System.out.println("Previous Hash: " + block.previousHash);
            System.out.println("Hash: " + block.hash);
            System.out.println("Nonce: " + block.nonce);
            System.out.println("Transactions:");
            for (String transaction : block.transactions) {
                System.out.println("  - " + transaction);
            }
        }
        System.out.println("---------------------------------");
    }
}

