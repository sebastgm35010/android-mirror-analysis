package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class bw extends aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ by f39761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f39762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39763c;

    public bw(by byVar, int i7) {
        this.f39761a = byVar;
        this.f39762b = byVar.g(i7);
        this.f39763c = i7;
    }

    private final void a() {
        int i7 = this.f39763c;
        if (i7 == -1 || i7 >= this.f39761a.size() || !com.google.android.libraries.navigation.internal.ya.am.a(this.f39762b, this.f39761a.g(this.f39763c))) {
            this.f39763c = this.f39761a.f(this.f39762b);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getKey() {
        return this.f39762b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getValue() {
        Map mapN = this.f39761a.n();
        if (mapN != null) {
            return mapN.get(this.f39762b);
        }
        a();
        int i7 = this.f39763c;
        if (i7 == -1) {
            return null;
        }
        return this.f39761a.j(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map mapN = this.f39761a.n();
        if (mapN != null) {
            return mapN.put(this.f39762b, obj);
        }
        a();
        int i7 = this.f39763c;
        if (i7 == -1) {
            this.f39761a.put(this.f39762b, obj);
            return null;
        }
        by byVar = this.f39761a;
        Object objJ = byVar.j(i7);
        byVar.t(this.f39763c, obj);
        return objJ;
    }
}
