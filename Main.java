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
    }
}
