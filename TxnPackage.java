import java.util.HashSet;
import java.util.Set;

public class TxnPackage {
    Set<Integer> txIds = new HashSet<>();
    int totalSize = 0;
    int totalFee = 0;

    double ratio() {
        return (double) totalFee / totalSize;
    }
}
