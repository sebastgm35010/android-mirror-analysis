package com.google.android.libraries.navigation.internal.aev;

import com.google.android.libraries.navigation.internal.aer.ax;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
final class h extends ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f18883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f18884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18885c;

    public h(List list, AtomicInteger atomicInteger) {
        ar.b(!list.isEmpty(), "empty list");
        this.f18883a = list;
        this.f18884b = atomicInteger;
        Iterator it = list.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((ax) it.next()).hashCode();
        }
        this.f18885c = iHashCode;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (hVar == this) {
            return true;
        }
        return this.f18885c == hVar.f18885c && this.f18884b == hVar.f18884b && this.f18883a.size() == hVar.f18883a.size() && new HashSet(this.f18883a).containsAll(hVar.f18883a);
    }

    public final int hashCode() {
        return this.f18885c;
    }

    public final String toString() {
        ak akVarA = al.a(h.class);
        akVarA.g("subchannelPickers", this.f18883a);
        return akVarA.toString();
    }
}
