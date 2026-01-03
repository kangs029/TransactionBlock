import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/*
Time: O(N log N) due to heap operations

Space: O(N) for the heap */
public class MaximizeFee {

    public List<Integer> getMaximizeFee(List<Transaction> transactions, int blockSize){
        PriorityQueue<Transaction> maxFeePerSize=new PriorityQueue<>((a,b)->Double.compare(a.feePerSize(),b.feePerSize()));

        List<Integer> result=new ArrayList<>();
        maxFeePerSize.addAll(transactions);

        int used=0;
        while(!maxFeePerSize.isEmpty()){
            Transaction top=maxFeePerSize.peek();
            if(used+top.getSize()<=blockSize){
                used+=top.getSize();
                result.add(top.getId());
            }
            maxFeePerSize.poll();
        }
        return result;
    }
}
