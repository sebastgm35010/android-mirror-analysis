package com.google.android.libraries.navigation.internal.yc;

import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class lk implements Comparator {
    protected lk() {
    }

    public lk aw() {
        return new ld(this);
    }

    public lk b() {
        return new le(this);
    }

    public lk c() {
        return new ma(this);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    public final Object d(Iterator it) {
        Object next = it.next();
        while (it.hasNext()) {
            next = e(next, it.next());
        }
        return next;
    }

    public Object e(Object obj, Object obj2) {
        return compare(obj, obj2) >= 0 ? obj : obj2;
    }

    public final Object f(Iterator it) {
        Object next = it.next();
        while (it.hasNext()) {
            next = g(next, it.next());
        }
        return next;
    }

    public Object g(Object obj, Object obj2) {
        return compare(obj, obj2) <= 0 ? obj : obj2;
    }
}
