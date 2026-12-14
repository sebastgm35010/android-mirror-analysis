package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class dr extends aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final dz f39819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f39820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f39821c;

    public dr(dz dzVar, int i7) {
        this.f39819a = dzVar;
        this.f39820b = dzVar.f39834b[i7];
        this.f39821c = i7;
    }

    private final void a() {
        int i7 = this.f39821c;
        if (i7 != -1) {
            dz dzVar = this.f39819a;
            if (i7 <= dzVar.f39835c && com.google.android.libraries.navigation.internal.ya.am.a(this.f39820b, dzVar.f39834b[i7])) {
                return;
            }
        }
        this.f39821c = this.f39819a.e(this.f39820b);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getKey() {
        return this.f39820b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getValue() {
        a();
        int i7 = this.f39821c;
        if (i7 == -1) {
            return null;
        }
        return this.f39819a.f39833a[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        int i7 = this.f39821c;
        if (i7 == -1) {
            this.f39819a.l(this.f39820b, obj);
            return null;
        }
        Object obj2 = this.f39819a.f39833a[i7];
        if (com.google.android.libraries.navigation.internal.ya.am.a(obj2, obj)) {
            return obj;
        }
        this.f39819a.m(this.f39821c, obj);
        return obj2;
    }
}
