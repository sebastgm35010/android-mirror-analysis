package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class gx {
    public static nj a(Iterator it) {
        com.google.android.libraries.navigation.internal.ya.ar.q(it);
        return it instanceof nj ? (nj) it : new gp(it);
    }

    public static Object b(Iterator it, Object obj) {
        return it.hasNext() ? it.next() : obj;
    }

    static Object c(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    public static Iterator d(Iterator it, com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(aaVar);
        return new gr(it, aaVar);
    }

    static void e(Iterator it) {
        com.google.android.libraries.navigation.internal.ya.ar.q(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static boolean f(Collection collection, Iterator it) {
        com.google.android.libraries.navigation.internal.ya.ar.q(collection);
        com.google.android.libraries.navigation.internal.ya.ar.q(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static boolean g(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean h(Iterator it, Collection collection) {
        com.google.android.libraries.navigation.internal.ya.ar.q(collection);
        boolean z6 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z6 = true;
            }
        }
        return z6;
    }

    public static gv i(Iterator it) {
        return it instanceof gv ? (gv) it : new gv(it);
    }
}
