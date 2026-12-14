package com.google.android.libraries.navigation.internal.yc;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes4.dex */
class ja extends hy implements jc {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile jd f40064b;

    public ja(ReferenceQueue referenceQueue, Object obj, int i7) {
        super(referenceQueue, obj, i7);
        this.f40064b = jg.f40071a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.id
    public final Object d() {
        return this.f40064b.get();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jc
    public final jd e() {
        return this.f40064b;
    }
}
