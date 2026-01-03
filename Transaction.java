public class Transaction {
    private int id;
    private int size;
    private int fee;
    
    public Transaction(int id, int size, int fee) {
        this.id = id;
        this.size = size;
        this.fee = fee;
    }

    public double feePerSize(){
        return (double)fee/size;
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
    
}
