import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;

public class Block {
    public int index;
    public long timestamp;
    public ArrayList<String> transactions;
    public String previousHash;
    public String hash;
    public int nonce;

    public Block(int index, ArrayList<String> transactions, String previousHash) {
        this.index = index;
        this.timestamp = new Date().getTime();
        this.transactions = transactions;
        this.previousHash = previousHash;
        this.nonce = 0;
        this.hash = calculateHash();
    }

    public String calculateHash() {
        StringBuilder transactionsString = new StringBuilder();
        for (String transaction : transactions) {
            transactionsString.append(transaction);
        }
        String calculatedhash = StringUtil.applySha256(
                index +
                timestamp +
                transactionsString.toString() +
                previousHash +
                nonce
                );
        return calculatedhash;
    }

    public void mineBlock(int difficulty) {
        String target = new String(new char[difficulty]).replace("\0", "0");
        while(!hash.substring( 0, difficulty).equals(target)) {
            nonce ++;
            hash = calculateHash();
        }
        System.out.println("Block Mined!!! : " + hash);
    }
}

