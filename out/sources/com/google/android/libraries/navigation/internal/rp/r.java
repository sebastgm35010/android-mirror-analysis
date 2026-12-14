package com.google.android.libraries.navigation.internal.rp;

import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public enum r {
    LOUDER(20),
    NORMAL(10),
    SOFTER(0);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34711d;

    r(int i7) {
        this.f34711d = i7;
    }

    public static r a(com.google.android.libraries.navigation.internal.hi.d dVar) {
        r rVar = (r) dVar.g(y.aH, r.class, NORMAL);
        ar.q(rVar);
        return rVar;
    }
}
