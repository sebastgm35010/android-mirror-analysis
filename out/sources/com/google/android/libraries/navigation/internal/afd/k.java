package com.google.android.libraries.navigation.internal.afd;

import java.util.Comparator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class k implements ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f20146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f20147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f20148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ o f20149d;

    private k(o oVar, int i7, int i8, boolean z6) {
        this.f20149d = oVar;
        this.f20147b = i7;
        this.f20148c = i8;
        this.f20146a = z6;
    }

    private final int b() {
        return this.f20146a ? this.f20148c : this.f20149d.f20154b;
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aU */
    public final ay trySplit() {
        int iB = b();
        int i7 = this.f20147b;
        int i8 = (iB - i7) >> 1;
        if (i8 <= 1) {
            return null;
        }
        this.f20148c = iB;
        int i9 = i8 + i7;
        this.f20147b = i9;
        this.f20146a = true;
        return new k(this.f20149d, i7, i9, true);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16720;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ay
    public final /* synthetic */ x d() {
        return ax.d();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return b() - this.f20147b;
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        ax.b(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        return d();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return ax.c(this, consumer);
    }

    public k(o oVar) {
        this(oVar, 0, oVar.f20154b, false);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        ag agVar = (ag) obj;
        int iB = b();
        while (true) {
            int i7 = this.f20147b;
            if (i7 >= iB) {
                return;
            }
            agVar.d(this.f20149d.f20153a[i7]);
            this.f20147b++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        ag agVar = (ag) obj;
        int i7 = this.f20147b;
        if (i7 >= b()) {
            return false;
        }
        short[] sArr = this.f20149d.f20153a;
        this.f20147b = i7 + 1;
        agVar.d(sArr[i7]);
        return true;
    }
}
