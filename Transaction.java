import java.util.ArrayList;
import java.util.List;

public class Transaction {
    private int id;
    private int size;
    private int fee;
    private List<Transaction> child;
    
    public Transaction(int id, int size, int fee) {
        this.id = id;
        this.size = size;
        this.fee = fee;
        this.child=new ArrayList<>();
    }

    public double feePerSize(){
        return (double)fee/size;
    }

    public void addChild(Transaction txn){
        child.add(txn);
    }
    public int getId() {
        return id;
    }

    public int getSize() {
        return size;
    }

    public int getFee() {
        return fee;
    }
    public List<Transaction> getChild() {
        return child;
    }
    
}
