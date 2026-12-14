package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class gb implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f19884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ gc f19887d;

    private gb(gc gcVar, int i7, int i8, boolean z6) {
        this.f19887d = gcVar;
        this.f19885b = i7;
        this.f19886c = i8;
        this.f19884a = z6;
    }

    private final int a() {
        return this.f19884a ? this.f19886c : this.f19887d.f19889b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final hj trySplit() {
        throw null;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16465;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return a() - this.f19885b;
    }

    @Override // java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        int iA = a();
        while (true) {
            int i7 = this.f19885b;
            if (i7 >= iA) {
                return;
            }
            consumer.accept(this.f19887d.f19888a[i7]);
            this.f19885b++;
        }
    }

    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        int i7 = this.f19885b;
        if (i7 >= a()) {
            return false;
        }
        Object[] objArr = this.f19887d.f19888a;
        this.f19885b = i7 + 1;
        consumer.accept(objArr[i7]);
        return true;
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        int iA = a();
        int i7 = this.f19885b;
        int i8 = (iA - i7) >> 1;
        if (i8 <= 1) {
            return null;
        }
        this.f19886c = iA;
        int i9 = i8 + i7;
        this.f19885b = i9;
        this.f19884a = true;
        return new gb(this.f19887d, i7, i9, true);
    }

    public gb(gc gcVar) {
        this(gcVar, 0, gcVar.f19889b, false);
    }
}
