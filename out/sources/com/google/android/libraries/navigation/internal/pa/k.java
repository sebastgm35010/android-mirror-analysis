package com.google.android.libraries.navigation.internal.pa;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pb.a f30982a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f30984c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gb.k f30983b = new com.google.android.libraries.navigation.internal.gb.k(50, com.google.android.libraries.navigation.internal.gb.h.INDOOR_ACTIVE_LEVELS, null);

    public final com.google.android.libraries.navigation.internal.pb.c a(com.google.android.libraries.navigation.internal.pb.a aVar) {
        if (aVar == null) {
            return null;
        }
        j jVar = (j) this.f30983b.f(aVar.f31033a);
        if (jVar == null) {
            return aVar.a();
        }
        int i7 = jVar.f30981b;
        if (i7 != -1) {
            return aVar.b(i7);
        }
        return null;
    }

    public final String toString() {
        return String.format("[focused: %s]", this.f30982a);
    }
}
