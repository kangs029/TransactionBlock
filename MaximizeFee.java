import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/*
Time: O(N log N) due to heap operations

Space: O(N) for the heap */
public class MaximizeFee {
    Map<Transaction,Integer> inDegree=new HashMap<>();

    public List<Integer> getMaxFeeParentChild(List<Transaction> transactions, int blockSize){
        PriorityQueue<Transaction> maxFeePerSizeParentFirst=new PriorityQueue<>((a,b)->Double.compare(a.feePerSize(),b.feePerSize()));

        List<Integer> result=new ArrayList<>();

        for(Transaction txn:transactions){
            inDegree.put(txn,0);
        }
        for (Transaction txn : transactions) {
            for (Transaction ch : txn.getChild()) {
                inDegree.put(ch, inDegree.get(ch) + 1);
            }
        }

        for(Transaction txn:transactions){
            if(inDegree.get(txn)==0){
                maxFeePerSizeParentFirst.offer(txn);//parent first
            }
        }

        int used=0;
        while(!maxFeePerSizeParentFirst.isEmpty() && used<blockSize){
            Transaction top=maxFeePerSizeParentFirst.poll();
            if(used+top.getSize()<=blockSize){
                used+=top.getSize();
                result.add(top.getId());

                for(Transaction ch:top.getChild()){
                    inDegree.put(ch,inDegree.get(ch)-1);
                    if(inDegree.get(ch)==0){
                        maxFeePerSizeParentFirst.offer(ch);
                    }
                }
            }
        }
        return result;
    }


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
