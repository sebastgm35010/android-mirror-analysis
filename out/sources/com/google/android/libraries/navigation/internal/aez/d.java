package com.google.android.libraries.navigation.internal.aez;

import java.util.Comparator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class d implements ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f18991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f18992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f18993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ e f18994d;

    private d(e eVar, int i7, int i8, boolean z6) {
        this.f18994d = eVar;
        this.f18992b = i7;
        this.f18993c = i8;
        this.f18991a = z6;
    }

    private final int c() {
        return this.f18991a ? this.f18993c : this.f18994d.f18996b;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.ao
    public final /* synthetic */ o a() {
        return an.d();
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ao trySplit() {
        int iC = c();
        int i7 = this.f18992b;
        int i8 = (iC - i7) >> 1;
        if (i8 <= 1) {
            return null;
        }
        this.f18993c = iC;
        int i9 = i8 + i7;
        this.f18992b = i9;
        this.f18991a = true;
        return new d(this.f18994d, i7, i9, true);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16721;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return c() - this.f18992b;
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        an.b(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        return a();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return an.c(this, consumer);
    }

    public d(e eVar) {
        this(eVar, 0, eVar.f18996b, false);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        s sVar = (s) obj;
        int iC = c();
        while (true) {
            int i7 = this.f18992b;
            if (i7 >= iC) {
                return;
            }
            sVar.c(this.f18994d.f18995a[i7]);
            this.f18992b++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        s sVar = (s) obj;
        int i7 = this.f18992b;
        if (i7 >= c()) {
            return false;
        }
        float[] fArr = this.f18994d.f18995a;
        this.f18992b = i7 + 1;
        sVar.c(fArr[i7]);
        return true;
    }
}
