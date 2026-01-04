import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/*
Time: O(N log N) due to heap operations

Space: O(N) for the heap */
public class MaximizeFee {
    Map<Integer, Transaction> txMap = new HashMap<>();
    Set<Integer> selected = new HashSet<>();
    public List<Integer> getMaxFeeWithCPFP(List<Transaction> transactions,int blockSize) {
        for (Transaction tx : transactions) {
            txMap.put(tx.getId(), tx);
        }

        List<Integer> result = new ArrayList<>();
        PriorityQueue<TxnPackage> pq =new PriorityQueue<>((a, b) -> Double.compare(b.ratio(), a.ratio()));

        // Build initial packages
        for (Transaction tx : transactions) {
            TxnPackage pkg = buildPackage(tx.getId());
            if (pkg != null) {
                pq.offer(pkg);
            }
        }

        int usedSize = 0;
        while (!pq.isEmpty()) {
            TxnPackage best = pq.poll();

            // Skip overlapping packages 
            boolean overlap = false;
            for (int txId : best.txIds) {
                if (selected.contains(txId)) {
                    overlap = true;
                    break;
                }
            }
            if (overlap) continue;

            if (usedSize + best.totalSize > blockSize) {
                continue;
            }
            
            // Accept entire package
            for (int txid : best.txIds) {
                selected.add(txid);
                result.add(txid);
            }
            usedSize += best.totalSize;

            // Rebuild heap since packages change
            pq.clear();
            for (Transaction tx : transactions) {
                if (!selected.contains(tx.getId())) {
                    TxnPackage pkg = buildPackage(tx.getId());
                    if (pkg != null) {
                        pq.offer(pkg);
                    }
                }
            }
        }
        return result;
    }
    private TxnPackage buildPackage(int txId) {
        TxnPackage pkg = new TxnPackage();
        int curr = txId;

        while (curr != -1 && !selected.contains(curr)) {
            Transaction tx = txMap.get(curr);
            if (tx == null) return null;

            pkg.txIds.add(curr);
            pkg.totalSize += tx.getSize();
            pkg.totalFee += tx.getFee();

            curr = (tx.getParentId() == null) ? -1 : tx.getParentId();
        }

        return pkg.txIds.isEmpty() ? null : pkg;
    }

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
