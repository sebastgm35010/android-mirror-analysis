package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class f extends e {
    public static ArrayList g(Object... elements) {
        Intrinsics.j(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new a(elements, true));
    }

    public static final Collection h(Object[] objArr) {
        Intrinsics.j(objArr, "<this>");
        return new a(objArr, false);
    }

    public static final int i(List list, Comparable comparable, int i7, int i8) {
        Intrinsics.j(list, "<this>");
        s(list.size(), i7, i8);
        int i9 = i8 - 1;
        while (i7 <= i9) {
            int i10 = (i7 + i9) >>> 1;
            int iD = kotlin.comparisons.b.d((Comparable) list.get(i10), comparable);
            if (iD < 0) {
                i7 = i10 + 1;
            } else {
                if (iD <= 0) {
                    return i10;
                }
                i9 = i10 - 1;
            }
        }
        return -(i7 + 1);
    }

    public static /* synthetic */ int j(List list, Comparable comparable, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            i8 = list.size();
        }
        return i(list, comparable, i7, i8);
    }

    public static List k() {
        return EmptyList.f48834b;
    }

    public static IntRange l(Collection collection) {
        Intrinsics.j(collection, "<this>");
        return new IntRange(0, collection.size() - 1);
    }

    public static int m(List list) {
        Intrinsics.j(list, "<this>");
        return list.size() - 1;
    }

    public static List n(Object... elements) {
        Intrinsics.j(elements, "elements");
        return elements.length > 0 ? ArraysKt___ArraysJvmKt.f(elements) : k();
    }

    public static List o(Object obj) {
        return obj != null ? e.e(obj) : k();
    }

    public static List p(Object... elements) {
        Intrinsics.j(elements, "elements");
        return ArraysKt___ArraysKt.H(elements);
    }

    public static List q(Object... elements) {
        Intrinsics.j(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new a(elements, true));
    }

    public static final List r(List list) {
        Intrinsics.j(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : e.e(list.get(0));
        }
        return k();
    }

    private static final void s(int i7, int i8, int i9) {
        if (i8 > i9) {
            throw new IllegalArgumentException("fromIndex (" + i8 + ") is greater than toIndex (" + i9 + ").");
        }
        if (i8 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i8 + ") is less than zero.");
        }
        if (i9 <= i7) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i9 + ") is greater than size (" + i7 + ").");
    }

    public static void t() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void u() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
