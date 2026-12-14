package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class be implements Iterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f20999b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bs.be");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final be f21000c;

    static {
        int i7 = er.f39868d;
        f21000c = new l(lr.f40142a, -1, null);
    }

    public static be g(bd bdVar) {
        return h(0, er.q(bdVar));
    }

    public static be h(int i7, List list) {
        if (list == null || list.isEmpty()) {
            return f21000c;
        }
        if (i7 < list.size() && i7 >= 0) {
            return new l(er.o(list), i7, ((bd) list.get(0)).f20980h);
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f20999b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(82)).t("selectedIndex %d not in loaded RouteList, which has size %d.", i7, list.size());
        return f21000c;
    }

    public static be i(int i7, bd... bdVarArr) {
        return h(i7, Arrays.asList(bdVarArr));
    }

    public abstract int a();

    public abstract er b();

    public abstract com.google.android.libraries.navigation.internal.acv.al c();

    public final int d() {
        return b().size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final bd e(int i7) {
        return (bd) b().get(i7);
    }

    public final bd f() {
        if (k()) {
            return e(a());
        }
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return b().iterator();
    }

    public final be j(int i7) {
        boolean z6 = false;
        if (i7 >= 0 && i7 < b().size()) {
            z6 = true;
        }
        com.google.android.libraries.navigation.internal.ya.ar.b(z6, "The selected route index is out of bounds.");
        return new l(b(), i7, c());
    }

    public final boolean k() {
        return !b().isEmpty();
    }

    public final boolean l() {
        return b().isEmpty();
    }
}
