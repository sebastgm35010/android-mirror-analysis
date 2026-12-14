package kotlin.collections;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class l extends k {
    public static List O(List list) {
        Intrinsics.j(list, "<this>");
        return new ReversedList(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int P(List list, int i7) {
        if (i7 >= 0 && i7 <= f.m(list)) {
            return f.m(list) - i7;
        }
        throw new IndexOutOfBoundsException("Element index " + i7 + " must be in range [" + new IntRange(0, f.m(list)) + "].");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Q(List list, int i7) {
        return f.m(list) - i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int R(List list, int i7) {
        if (i7 >= 0 && i7 <= list.size()) {
            return list.size() - i7;
        }
        throw new IndexOutOfBoundsException("Position index " + i7 + " must be in range [" + new IntRange(0, list.size()) + "].");
    }
}
