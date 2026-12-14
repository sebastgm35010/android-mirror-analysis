package com.google.android.libraries.navigation.internal.yc;

import com.mapbox.search.result.SearchAddress;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class da implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.an f39815a;

    protected da() {
        this.f39815a = com.google.android.libraries.navigation.internal.ya.a.f39427a;
    }

    public static da a(Iterable... iterableArr) {
        for (Iterable iterable : iterableArr) {
            com.google.android.libraries.navigation.internal.ya.ar.q(iterable);
        }
        return new cz(iterableArr);
    }

    public static da c(Iterable iterable) {
        return iterable instanceof da ? (da) iterable : new cx(iterable, iterable);
    }

    public final da b(com.google.android.libraries.navigation.internal.ya.as asVar) {
        return c(go.a(g(), asVar));
    }

    public final da d(com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        return c(go.b(g(), aaVar));
    }

    public final er e() {
        return er.n(g());
    }

    public final ez f(com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        Iterable iterableG = g();
        return iterableG instanceof Collection ? jy.c(iterableG.iterator(), aaVar, ez.h(((Collection) iterableG).size())) : jy.c(iterableG.iterator(), aaVar, new ev());
    }

    public final Iterable g() {
        return (Iterable) this.f39815a.e(this);
    }

    public final boolean h(com.google.android.libraries.navigation.internal.ya.as asVar) {
        Iterator it = g().iterator();
        int i7 = 0;
        while (it.hasNext()) {
            if (!asVar.a(it.next())) {
                i7++;
            } else if (i7 != -1) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        Iterator it = g().iterator();
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        boolean z6 = true;
        while (it.hasNext()) {
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append(it.next());
            z6 = false;
        }
        sb.append(']');
        return sb.toString();
    }

    public da(Iterable iterable) {
        this.f39815a = com.google.android.libraries.navigation.internal.ya.an.i(iterable);
    }
}
