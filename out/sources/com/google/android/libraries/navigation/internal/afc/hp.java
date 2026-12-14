package com.google.android.libraries.navigation.internal.afc;

import java.util.Comparator;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class hp implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f19948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19949b = false;

    public hp(Object obj) {
        this.f19948a = obj;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final hj trySplit() {
        throw null;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return (this.f19948a != null ? 256 : 0) | 17493;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return this.f19949b ? 0L : 1L;
    }

    @Override // java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        if (this.f19949b) {
            return;
        }
        this.f19949b = true;
        consumer.accept(this.f19948a);
    }

    @Override // java.util.Spliterator
    public final Comparator getComparator() {
        return null;
    }

    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        if (this.f19949b) {
            return false;
        }
        this.f19949b = true;
        consumer.accept(this.f19948a);
        return true;
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        return null;
    }
}
