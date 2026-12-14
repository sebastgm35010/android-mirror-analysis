package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class k extends j {
    public static boolean A(Collection collection, Iterable elements) {
        Intrinsics.j(collection, "<this>");
        Intrinsics.j(elements, "elements");
        if (elements instanceof Collection) {
            return collection.addAll((Collection) elements);
        }
        Iterator it = elements.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z6 = true;
            }
        }
        return z6;
    }

    public static boolean B(Collection collection, Object[] elements) {
        Intrinsics.j(collection, "<this>");
        Intrinsics.j(elements, "elements");
        return collection.addAll(ArraysKt___ArraysJvmKt.f(elements));
    }

    public static Collection C(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            iterable = CollectionsKt___CollectionsKt.S0(iterable);
        }
        return (Collection) iterable;
    }

    private static final boolean D(Iterable iterable, Function1 function1, boolean z6) {
        Iterator it = iterable.iterator();
        boolean z7 = false;
        while (it.hasNext()) {
            if (((Boolean) function1.invoke(it.next())).booleanValue() == z6) {
                it.remove();
                z7 = true;
            }
        }
        return z7;
    }

    private static final boolean E(List list, Function1 function1, boolean z6) {
        int i7;
        if (!(list instanceof RandomAccess)) {
            Intrinsics.h(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return D(TypeIntrinsics.b(list), function1, z6);
        }
        int iM = f.m(list);
        if (iM >= 0) {
            int i8 = 0;
            i7 = 0;
            while (true) {
                Object obj = list.get(i8);
                if (((Boolean) function1.invoke(obj)).booleanValue() != z6) {
                    if (i7 != i8) {
                        list.set(i7, obj);
                    }
                    i7++;
                }
                if (i8 == iM) {
                    break;
                }
                i8++;
            }
        } else {
            i7 = 0;
        }
        if (i7 >= list.size()) {
            return false;
        }
        int iM2 = f.m(list);
        if (i7 > iM2) {
            return true;
        }
        while (true) {
            list.remove(iM2);
            if (iM2 == i7) {
                return true;
            }
            iM2--;
        }
    }

    public static boolean F(Iterable iterable, Function1 predicate) {
        Intrinsics.j(iterable, "<this>");
        Intrinsics.j(predicate, "predicate");
        return D(iterable, predicate, true);
    }

    public static final boolean G(Collection collection, Iterable elements) {
        Intrinsics.j(collection, "<this>");
        Intrinsics.j(elements, "elements");
        return collection.removeAll(C(elements));
    }

    public static boolean H(List list, Function1 predicate) {
        Intrinsics.j(list, "<this>");
        Intrinsics.j(predicate, "predicate");
        return E(list, predicate, true);
    }

    public static Object I(List list) {
        Intrinsics.j(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    public static Object J(List list) {
        Intrinsics.j(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(f.m(list));
    }

    public static final boolean K(Collection collection, Iterable elements) {
        Intrinsics.j(collection, "<this>");
        Intrinsics.j(elements, "elements");
        return collection.retainAll(C(elements));
    }
}
