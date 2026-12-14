package com.google.android.libraries.navigation.internal.aer;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f18451a = new o(new k(), l.f18450a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f18452b = new ConcurrentHashMap();

    public o(n... nVarArr) {
        for (int i7 = 0; i7 < 2; i7++) {
            n nVar = nVarArr[i7];
            this.f18452b.put(nVar.a(), nVar);
        }
    }
}
