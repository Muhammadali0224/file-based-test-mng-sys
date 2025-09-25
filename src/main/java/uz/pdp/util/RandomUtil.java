package uz.pdp.util;

import java.util.Collections;
import java.util.List;

public class RandomUtil {
    public static <T> void shuffleList(List<T> list) {
        Collections.shuffle(list);
    }
}
