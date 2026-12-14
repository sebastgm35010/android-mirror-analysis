package com.google.android.libraries.navigation.internal.yc;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
final class je extends WeakReference implements jd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final id f40067a;

    public je(ReferenceQueue referenceQueue, Object obj, id idVar) {
        super(obj, referenceQueue);
        this.f40067a = idVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jd
    public final id a() {
        return this.f40067a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jd
    public final jd b(ReferenceQueue referenceQueue, id idVar) {
        return new je(referenceQueue, get(), idVar);
    }
}
