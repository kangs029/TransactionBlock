import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Transaction> transactions = List.of(
            new Transaction(1, 10, 60),
            new Transaction(2, 20, 100),
            new Transaction(3, 30, 120)
        );

        int blockSize = 50;

        MaximizeFee maximizeFee = new MaximizeFee();
        List<Integer> result = maximizeFee.getMaximizeFee(transactions, blockSize);

       System.out.println("Selected transaction IDs: " + result);

        System.out.println("***************************************************");

        Transaction t1=new Transaction(1, 10, 60);
        Transaction t2=new Transaction(2, 20, 100);
        Transaction t3=new Transaction(3, 30, 120);
        t1.addChild(t2);
        
        List<Transaction> transactions2 = List.of(t1,t2,t3);
        List<Integer> result2 = maximizeFee.getMaxFeeParentChild(transactions2, blockSize);
        System.out.println("Selected transaction IDs: " + result2);

        System.out.println("*************************************************");
        /*
         * Test Case:
         * P -> C1 -> C2
         * plus an independent transaction X
         */

        Transaction P  = new Transaction(1, 20, 1);
        Transaction C1 = new Transaction(2, 10, 1);
        Transaction C2 = new Transaction(3, 10, 100);
        Transaction X  = new Transaction(4, 10, 25);

        C1.addParent(P.getId());
        C2.addParent(C1.getId());

        List<Transaction> transactions3 = List.of(P, C1, C2, X);
        int blockSize3 = 30;

        List<Integer> result3 = maximizeFee.getMaxFeeWithCPFP(transactions3, blockSize3);

        System.out.println("Selected transaction IDs: " + result3);
    }
}
