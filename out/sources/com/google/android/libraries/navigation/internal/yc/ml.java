package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ml {
    public static int a(Set set) {
        Iterator it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static fu b(Iterable iterable) {
        if (iterable instanceof Collection) {
            return iterable.isEmpty() ? lx.f40159a : el.h(EnumSet.copyOf((Collection) iterable));
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return lx.f40159a;
        }
        EnumSet enumSetOf = EnumSet.of((Enum) it.next());
        gx.f(enumSetOf, it);
        return el.h(enumSetOf);
    }

    public static fu c(Enum r6, Enum... enumArr) {
        return el.h(EnumSet.of(r6, enumArr));
    }

    public static mj d(Set set, Set set2) {
        com.google.android.libraries.navigation.internal.ya.ar.r(set, "set1");
        com.google.android.libraries.navigation.internal.ya.ar.r(set2, "set2");
        return new mh(set, set2);
    }

    public static HashSet e(Object... objArr) {
        HashSet hashSetF = f(objArr.length);
        Collections.addAll(hashSetF, objArr);
        return hashSetF;
    }

    public static HashSet f(int i7) {
        return new HashSet(jy.a(i7));
    }

    public static NavigableSet g(NavigableSet navigableSet) {
        return ((navigableSet instanceof eg) || (navigableSet instanceof mk)) ? navigableSet : new mk(navigableSet);
    }

    public static Set h() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    static boolean i(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    static boolean j(Set set, Collection collection) {
        com.google.android.libraries.navigation.internal.ya.ar.q(collection);
        if (collection instanceof kq) {
            collection = ((kq) collection).l();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? k(set, collection.iterator()) : gx.h(set.iterator(), collection);
    }

    static boolean k(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }
}
