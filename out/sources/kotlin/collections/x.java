package kotlin.collections;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class x extends w {
    public static Set e() {
        return EmptySet.f48835b;
    }

    public static LinkedHashSet f(Object... elements) {
        Intrinsics.j(elements, "elements");
        return (LinkedHashSet) ArraysKt___ArraysKt.r0(elements, new LinkedHashSet(s.e(elements.length)));
    }

    public static final Set g(Set set) {
        Intrinsics.j(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : w.d(set.iterator().next());
        }
        return e();
    }

    public static Set h(Object... elements) {
        Intrinsics.j(elements, "elements");
        return ArraysKt___ArraysKt.L0(elements);
    }
}
