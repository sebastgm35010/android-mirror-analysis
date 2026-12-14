package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import java.lang.ref.PhantomReference;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public abstract class FinalizablePhantomReference<T> extends PhantomReference<T> implements FinalizableReference {
    protected FinalizablePhantomReference(@CheckForNull T t6, FinalizableReferenceQueue finalizableReferenceQueue) {
        super(t6, finalizableReferenceQueue.queue);
        finalizableReferenceQueue.cleanUp();
    }
}
