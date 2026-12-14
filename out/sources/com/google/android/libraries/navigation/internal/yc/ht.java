package com.google.android.libraries.navigation.internal.yc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class ht {
    static int a(int i7) {
        bo.d(i7, "arraySize");
        return com.google.android.libraries.navigation.internal.za.i.e(((long) i7) + 5 + ((long) (i7 / 10)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList b(Iterable iterable) {
        com.google.android.libraries.navigation.internal.ya.ar.q(iterable);
        return iterable instanceof Collection ? new ArrayList((Collection) iterable) : c(iterable.iterator());
    }

    public static ArrayList c(Iterator it) {
        ArrayList arrayList = new ArrayList();
        gx.f(arrayList, it);
        return arrayList;
    }

    @SafeVarargs
    public static ArrayList d(Object... objArr) {
        com.google.android.libraries.navigation.internal.ya.ar.q(objArr);
        ArrayList arrayList = new ArrayList(a(objArr.length));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static ArrayList e(int i7) {
        bo.d(i7, "initialArraySize");
        return new ArrayList(i7);
    }

    public static ArrayList f(int i7) {
        return new ArrayList(a(i7));
    }

    public static List g(List list) {
        if (list instanceof er) {
            return ((er) list).h();
        }
        if (list instanceof ho) {
            return ((ho) list).f40008a;
        }
        return list instanceof RandomAccess ? new hm(list) : new ho(list);
    }

    public static List h(List list, com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        return list instanceof RandomAccess ? new hq(list, aaVar) : new hs(list, aaVar);
    }

    public static boolean i(List list, Object obj) {
        if (obj == list) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (list2 instanceof RandomAccess) {
            for (int i7 = 0; i7 < size; i7++) {
                if (!com.google.android.libraries.navigation.internal.ya.am.a(list.get(i7), list2.get(i7))) {
                    return false;
                }
            }
            return true;
        }
        Iterator it = list.iterator();
        Iterator it2 = list2.iterator();
        while (it.hasNext()) {
            if (it2.hasNext() && com.google.android.libraries.navigation.internal.ya.am.a(it.next(), it2.next())) {
            }
        }
        return !it2.hasNext();
    }
}
