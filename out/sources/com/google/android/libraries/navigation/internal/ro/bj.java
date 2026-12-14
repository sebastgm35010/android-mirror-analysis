package com.google.android.libraries.navigation.internal.ro;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class bj implements com.google.android.libraries.navigation.internal.ze.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bo f34321a;

    public bj(bo boVar) {
        this.f34321a = boVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.t
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.ze.bh a(Object obj) throws Exception {
        com.google.android.libraries.navigation.internal.xr.a aVar = (com.google.android.libraries.navigation.internal.xr.a) obj;
        if (aVar == null || aVar == com.google.android.libraries.navigation.internal.xr.a.IDLE) {
            return com.google.android.libraries.navigation.internal.ze.ax.g(Boolean.FALSE);
        }
        final bo boVar = this.f34321a;
        com.google.android.libraries.navigation.internal.ze.bh bhVarH = com.google.android.libraries.navigation.internal.ze.j.h(com.google.android.libraries.navigation.internal.ze.ax.i(new Callable() { // from class: com.google.android.libraries.navigation.internal.ro.at
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Long.valueOf(boVar.f34341m);
            }
        }, boVar.f34338j), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.ro.bh
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj2) {
                Long l6 = (Long) obj2;
                long jC = this.f34319a.f34321a.f34335g.c();
                Objects.requireNonNull(l6);
                return Boolean.valueOf(jC - l6.longValue() < bo.f34327a);
            }
        }, this.f34321a.f34339k);
        com.google.android.libraries.navigation.internal.ze.ax.m(bhVarH, new bi(this), this.f34321a.f34339k);
        return bhVarH;
    }
}
