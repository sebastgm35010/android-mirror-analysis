package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class hg extends aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f39980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f39981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    hg f39982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    hg f39983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    hg f39984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    hg f39985f;

    public hg(Object obj, Object obj2) {
        this.f39980a = obj;
        this.f39981b = obj2;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getKey() {
        return this.f39980a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getValue() {
        return this.f39981b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f39981b;
        this.f39981b = obj;
        return obj2;
    }
}
