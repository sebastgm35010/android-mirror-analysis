package com.google.android.libraries.navigation.internal.yc;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
abstract class hy extends WeakReference implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f40028a;

    public hy(ReferenceQueue referenceQueue, Object obj, int i7) {
        super(obj, referenceQueue);
        this.f40028a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.id
    public final int a() {
        return this.f40028a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.id
    public id b() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.id
    public final Object c() {
        return get();
    }
}
