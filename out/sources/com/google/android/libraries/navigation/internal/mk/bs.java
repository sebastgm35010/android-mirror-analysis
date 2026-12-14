package com.google.android.libraries.navigation.internal.mk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28799a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f28800b = new ArrayList();

    public final void a(bu buVar) {
        com.google.android.libraries.navigation.internal.ya.ar.r(buVar, "Null item provided");
        this.f28800b.add(buVar);
    }

    public final void b(bt btVar, cs csVar) {
        com.google.android.libraries.navigation.internal.ya.ar.r(csVar, "Null viewModel provided");
        a(ah.a(btVar, csVar));
    }

    public final void c(bt btVar, Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            b(btVar, (cs) it.next());
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bs) {
            return ((bs) obj).f28800b.equals(this.f28800b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f28800b.hashCode();
    }
}
