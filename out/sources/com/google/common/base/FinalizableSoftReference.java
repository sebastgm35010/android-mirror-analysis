package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import java.lang.ref.SoftReference;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class FinalizableSoftReference<T> extends SoftReference<T> implements FinalizableReference {
    protected FinalizableSoftReference(@CheckForNull T t6, FinalizableReferenceQueue finalizableReferenceQueue) {
        super(t6, finalizableReferenceQueue.queue);
        finalizableReferenceQueue.cleanUp();
    }
}
