package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class m extends l {
    public static List S(Iterable iterable, Class klass) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(klass, "klass");
        return (List) T(iterable, new ArrayList(), klass);
    }

    public static final Collection T(Iterable iterable, Collection destination, Class klass) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(destination, "destination");
        Intrinsics.j(klass, "klass");
        for (Object obj : iterable) {
            if (klass.isInstance(obj)) {
                destination.add(obj);
            }
        }
        return destination;
    }

    public static final void U(List list) {
        Intrinsics.j(list, "<this>");
        Collections.reverse(list);
    }
}
