package com.google.android.libraries.navigation.internal.afd;

import java.util.Comparator;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ba implements ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final short[] f20125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20128d;

    public ba(short[] sArr, int i7, int i8) {
        this.f20125a = sArr;
        this.f20126b = i7;
        this.f20127c = i8;
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aU */
    public final ay trySplit() {
        int i7 = this.f20127c;
        int i8 = this.f20128d;
        int i9 = (i7 - i8) >> 1;
        if (i9 <= 1) {
            return null;
        }
        int i10 = this.f20126b + i8;
        this.f20128d = i8 + i9;
        return new ba(this.f20125a, i10, i9);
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
        return this.f20127c - this.f20128d;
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

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        ag agVar = (ag) obj;
        Objects.requireNonNull(agVar);
        while (true) {
            int i7 = this.f20128d;
            if (i7 >= this.f20127c) {
                return;
            }
            agVar.d(this.f20125a[this.f20126b + i7]);
            this.f20128d++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        ag agVar = (ag) obj;
        if (this.f20128d >= this.f20127c) {
            return false;
        }
        Objects.requireNonNull(agVar);
        short[] sArr = this.f20125a;
        int i7 = this.f20126b;
        int i8 = this.f20128d;
        this.f20128d = i8 + 1;
        agVar.d(sArr[i7 + i8]);
        return true;
    }
}
