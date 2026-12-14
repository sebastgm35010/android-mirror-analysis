package com.google.android.libraries.navigation.internal.yc;

import com.mapbox.search.result.SearchAddress;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public final class go {
    public static Iterable a(Iterable iterable, com.google.android.libraries.navigation.internal.ya.as asVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(iterable);
        com.google.android.libraries.navigation.internal.ya.ar.q(asVar);
        return new gk(iterable, asVar);
    }

    public static Iterable b(Iterable iterable, com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(iterable);
        return new gl(iterable, aaVar);
    }

    public static Object c(Iterable iterable, Object obj) {
        return gx.b(iterable.iterator(), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object d(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            if (iterable.isEmpty()) {
                throw new NoSuchElementException();
            }
            return iterable.get(iterable.size() - 1);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static Object e(Iterable iterable) {
        Iterator it = iterable.iterator();
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("expected one element but was: <");
        sb.append(next);
        for (int i7 = 0; i7 < 4 && it.hasNext(); i7++) {
            sb.append(SearchAddress.SEPARATOR);
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    public static boolean f(Collection collection, Iterable iterable) {
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        com.google.android.libraries.navigation.internal.ya.ar.q(iterable);
        return gx.f(collection, iterable.iterator());
    }

    public static boolean g(Iterable iterable, com.google.android.libraries.navigation.internal.ya.as asVar) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!asVar.a(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean h(Iterable iterable) {
        if (iterable instanceof Collection) {
            return ((Collection) iterable).isEmpty();
        }
        return !iterable.iterator().hasNext();
    }

    static Object[] i(Iterable iterable) {
        return k(iterable).toArray();
    }

    public static Object[] j(Iterable iterable, Object[] objArr) {
        return k(iterable).toArray(objArr);
    }

    private static Collection k(Iterable iterable) {
        return iterable instanceof Collection ? (Collection) iterable : ht.c(iterable.iterator());
    }
}
