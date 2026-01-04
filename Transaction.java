import java.util.ArrayList;
import java.util.List;

public class Transaction {
    private int id;
    private int size;
    private int fee;
    private Integer parentId;
    private List<Transaction> child;
    
    public Transaction(int id, int size, int fee) {
        this.id = id;
        this.size = size;
        this.fee = fee;
        this.child=new ArrayList<>();
        this.parentId=null;
    }

    public double feePerSize(){
        return (double)fee/size;
    }

    public void addChild(Transaction txn){
        child.add(txn);
    }
    public void addParent(Integer id){
        this.parentId=id;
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

    public Integer getParentId() {
        return parentId;
    }
    
}
