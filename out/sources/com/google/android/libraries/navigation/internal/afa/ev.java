package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ev implements eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19240b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f19242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    de f19243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ ex f19244f;

    public ev(ex exVar) {
        this.f19244f = exVar;
        this.f19239a = exVar.f19254d;
        this.f19241c = exVar.f19257g;
        this.f19242d = exVar.f19253c;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        eg.c(this, consumer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19241c != 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* synthetic */ Integer next() {
        return eg.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final int nextInt() {
        int i7;
        int i8;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19241c--;
        if (this.f19242d) {
            this.f19242d = false;
            ex exVar = this.f19244f;
            int i9 = exVar.f19254d;
            this.f19240b = i9;
            return exVar.f19251a[i9];
        }
        int[] iArr = this.f19244f.f19251a;
        do {
            i7 = this.f19239a - 1;
            this.f19239a = i7;
            if (i7 < 0) {
                this.f19240b = Integer.MIN_VALUE;
                return this.f19243e.n((-i7) - 1);
            }
            i8 = iArr[i7];
        } while (i8 == 0);
        this.f19240b = i7;
        return i8;
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i7;
        int i8 = this.f19240b;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        ex exVar = this.f19244f;
        int i9 = exVar.f19254d;
        if (i8 == i9) {
            exVar.f19253c = false;
            exVar.f19251a[i9] = 0;
        } else {
            int i10 = this.f19239a;
            if (i10 < 0) {
                exVar.m(this.f19243e.n((-i10) - 1));
                this.f19240b = -1;
                return;
            }
            int[] iArr = exVar.f19251a;
            loop0: while (true) {
                int i11 = this.f19244f.f19252b & (i8 + 1);
                while (true) {
                    i7 = iArr[i11];
                    if (i7 != 0) {
                        ex exVar2 = this.f19244f;
                        int iE = com.google.android.libraries.navigation.internal.aew.e.e(i7);
                        int i12 = exVar2.f19252b;
                        int i13 = iE & i12;
                        if (i8 > i11) {
                            if (i8 >= i13 && i13 > i11) {
                                break;
                            } else {
                                i11 = (i11 + 1) & i12;
                            }
                        } else if (i8 >= i13 || i13 > i11) {
                            break;
                        } else {
                            i11 = (i11 + 1) & i12;
                        }
                    } else {
                        break loop0;
                    }
                }
                if (i11 < i8) {
                    if (this.f19243e == null) {
                        this.f19243e = new de(2);
                    }
                    this.f19243e.c(iArr[i11]);
                }
                iArr[i8] = i7;
                i8 = i11;
            }
            iArr[i8] = 0;
        }
        this.f19244f.f19257g--;
        this.f19240b = -1;
    }

    @Override // java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.PrimitiveIterator
    public final void forEachRemaining(IntConsumer intConsumer) {
        ex exVar = this.f19244f;
        int[] iArr = exVar.f19251a;
        if (this.f19242d) {
            this.f19242d = false;
            int i7 = exVar.f19254d;
            this.f19240b = i7;
            intConsumer.accept(iArr[i7]);
            this.f19241c--;
        }
        while (this.f19241c != 0) {
            int i8 = this.f19239a - 1;
            this.f19239a = i8;
            if (i8 < 0) {
                this.f19240b = Integer.MIN_VALUE;
                intConsumer.accept(this.f19243e.n((-i8) - 1));
                this.f19241c--;
            } else {
                int i9 = iArr[i8];
                if (i9 != 0) {
                    this.f19240b = i8;
                    intConsumer.accept(i9);
                    this.f19241c--;
                }
            }
        }
    }
}
