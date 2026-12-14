package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
abstract class hx implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f40026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f40027b;

    public hx(Object obj, int i7) {
        this.f40026a = obj;
        this.f40027b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.id
    public final int a() {
        return this.f40027b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.id
    public id b() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.id
    public final Object c() {
        return this.f40026a;
    }
}
