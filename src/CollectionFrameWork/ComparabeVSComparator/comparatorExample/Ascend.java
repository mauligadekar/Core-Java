package CollectionFrameWork.ComparabeVSComparator.comparatorExample;

import java.util.Comparator;

public class Ascend implements Comparator<Integer> {

    @Override
    public int compare(Integer i1, Integer i2) {
        return i1.compareTo(i2);

        // No need to override equals method.
    }
}
