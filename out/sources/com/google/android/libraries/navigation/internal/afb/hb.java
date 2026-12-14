package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class hb implements gs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19566b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f19568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    fv f19569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ hd f19570f;

    public hb(hd hdVar) {
        this.f19570f = hdVar;
        this.f19565a = hdVar.f19580d;
        this.f19567c = hdVar.f19583g;
        this.f19568d = hdVar.f19579c;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        gr.c(this, consumer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19567c != 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ Long next() {
        return gr.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final long nextLong() {
        int i7;
        long j7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19567c--;
        if (this.f19568d) {
            this.f19568d = false;
            hd hdVar = this.f19570f;
            int i8 = hdVar.f19580d;
            this.f19566b = i8;
            return hdVar.f19577a[i8];
        }
        long[] jArr = this.f19570f.f19577a;
        do {
            i7 = this.f19565a - 1;
            this.f19565a = i7;
            if (i7 < 0) {
                this.f19566b = Integer.MIN_VALUE;
                return this.f19569e.m((-i7) - 1);
            }
            j7 = jArr[i7];
        } while (j7 == 0);
        this.f19566b = i7;
        return j7;
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i7;
        long j7;
        int i8 = this.f19566b;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        hd hdVar = this.f19570f;
        int i9 = hdVar.f19580d;
        if (i8 == i9) {
            hdVar.f19579c = false;
            hdVar.f19577a[i9] = 0;
        } else {
            int i10 = this.f19565a;
            if (i10 < 0) {
                hdVar.l(this.f19569e.m((-i10) - 1));
                this.f19566b = -1;
                return;
            }
            long[] jArr = hdVar.f19577a;
            loop0: while (true) {
                int i11 = i8 + 1;
                int i12 = this.f19570f.f19578b;
                while (true) {
                    i7 = i12 & i11;
                    j7 = jArr[i7];
                    if (j7 != 0) {
                        hd hdVar2 = this.f19570f;
                        int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(j7);
                        i11 = hdVar2.f19578b;
                        int i13 = iG & i11;
                        if (i8 > i7) {
                            if (i8 >= i13 && i13 > i7) {
                                break;
                            } else {
                                i12 = i7 + 1;
                            }
                        } else if (i8 >= i13 || i13 > i7) {
                            break;
                        } else {
                            i12 = i7 + 1;
                        }
                    } else {
                        break loop0;
                    }
                }
                if (i7 < i8) {
                    if (this.f19569e == null) {
                        this.f19569e = new fv(2);
                    }
                    this.f19569e.c(jArr[i7]);
                }
                jArr[i8] = j7;
                i8 = i7;
            }
            jArr[i8] = 0;
        }
        this.f19570f.f19583g--;
        this.f19566b = -1;
    }

    @Override // java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.PrimitiveIterator
    public final void forEachRemaining(LongConsumer longConsumer) {
        hd hdVar = this.f19570f;
        long[] jArr = hdVar.f19577a;
        if (this.f19568d) {
            this.f19568d = false;
            int i7 = hdVar.f19580d;
            this.f19566b = i7;
            longConsumer.accept(jArr[i7]);
            this.f19567c--;
        }
        while (this.f19567c != 0) {
            int i8 = this.f19565a - 1;
            this.f19565a = i8;
            if (i8 < 0) {
                this.f19566b = Integer.MIN_VALUE;
                longConsumer.accept(this.f19569e.m((-i8) - 1));
                this.f19567c--;
            } else {
                long j7 = jArr[i8];
                if (j7 != 0) {
                    this.f19566b = i8;
                    longConsumer.accept(j7);
                    this.f19567c--;
                }
            }
        }
    }
}
