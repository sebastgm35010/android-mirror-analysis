package com.google.android.libraries.navigation.internal.ps;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class bh implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bj f32519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Deque f32520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.ap f32521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32523e;

    public bh(bj bjVar, com.google.android.libraries.geo.mapcore.api.model.ap apVar, int i7) {
        this.f32519a = bjVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f32520b = arrayDeque;
        this.f32521c = apVar;
        this.f32522d = i7;
        arrayDeque.add(0);
        this.f32523e = -1;
        if (bjVar.h(i7)) {
            b();
        }
    }

    private final void b() {
        if (!this.f32520b.isEmpty()) {
            Integer num = (Integer) this.f32520b.pollFirst();
            com.google.android.libraries.navigation.internal.ya.ar.q(num);
            this.f32523e = num.intValue();
            while (true) {
                if (this.f32519a.h(this.f32523e)) {
                    bj bjVar = this.f32519a;
                    int i7 = this.f32523e;
                    bg bgVar = bjVar.f32530a[i7];
                    com.google.android.libraries.geo.mapcore.api.model.ap apVar = this.f32521c;
                    int i8 = bgVar.f32515a;
                    com.google.android.libraries.geo.mapcore.api.model.z zVar = apVar.f3651b;
                    if (i8 <= zVar.f3783a && bgVar.f32516b <= zVar.f3784b) {
                        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = apVar.f3650a;
                        if (bgVar.f32517c >= zVar2.f3783a && bgVar.f32518d >= zVar2.f3784b) {
                            int i9 = bjVar.f32531b;
                            int i10 = i9 - 1;
                            if (i7 >= bj.d(i10)) {
                                return;
                            }
                            int iE = bj.e(i7);
                            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(Integer.highestOneBit(iE + 1));
                            if (bj.d(i10) + ((iE - bj.d(iNumberOfTrailingZeros)) << ((i9 - iNumberOfTrailingZeros) - 1)) <= this.f32522d) {
                                this.f32523e = iE;
                            } else {
                                this.f32520b.offerFirst(Integer.valueOf(iE));
                                this.f32523e = bj.c(this.f32523e);
                            }
                        }
                    }
                }
                if (!this.f32520b.isEmpty()) {
                    Integer num2 = (Integer) this.f32520b.pollFirst();
                    com.google.android.libraries.navigation.internal.ya.ar.q(num2);
                    this.f32523e = num2.intValue();
                }
            }
        }
        this.f32523e = -1;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Integer next() {
        if (!hasNext()) {
            throw new IndexOutOfBoundsException();
        }
        int i7 = this.f32523e;
        b();
        return Integer.valueOf(i7);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f32523e >= 0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
