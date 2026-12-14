package com.google.android.libraries.navigation.internal.mq;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends f {
    @Override // com.google.android.libraries.navigation.internal.mq.f
    protected final Reference a(Object obj, ReferenceQueue referenceQueue) {
        return new WeakReference(obj, referenceQueue);
    }
}
