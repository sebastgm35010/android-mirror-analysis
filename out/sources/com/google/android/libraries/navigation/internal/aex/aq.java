package com.google.android.libraries.navigation.internal.aex;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class aq implements ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f18897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f18898b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f18899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f18900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    p f18901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ as f18902f;

    public aq(as asVar) {
        this.f18902f = asVar;
        this.f18897a = asVar.f18912d;
        this.f18899c = asVar.f18915g;
        this.f18900d = asVar.f18911c;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ak, com.google.android.libraries.navigation.internal.aex.ap
    public final /* synthetic */ Byte a() {
        return aj.a(this);
    }

    @Override // java.util.PrimitiveIterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void forEachRemaining(ah ahVar) {
        as asVar = this.f18902f;
        byte[] bArr = asVar.f18909a;
        if (this.f18900d) {
            this.f18900d = false;
            int i7 = asVar.f18912d;
            this.f18898b = i7;
            ahVar.c(bArr[i7]);
            this.f18899c--;
        }
        while (this.f18899c != 0) {
            int i8 = this.f18897a - 1;
            this.f18897a = i8;
            if (i8 < 0) {
                this.f18898b = Integer.MIN_VALUE;
                ahVar.c(this.f18901e.l((-i8) - 1));
                this.f18899c--;
            } else {
                byte b7 = bArr[i8];
                if (b7 != 0) {
                    this.f18898b = i8;
                    ahVar.c(b7);
                    this.f18899c--;
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ak
    public final byte c() {
        int i7;
        byte b7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f18899c--;
        if (this.f18900d) {
            this.f18900d = false;
            as asVar = this.f18902f;
            int i8 = asVar.f18912d;
            this.f18898b = i8;
            return asVar.f18909a[i8];
        }
        byte[] bArr = this.f18902f.f18909a;
        do {
            i7 = this.f18897a - 1;
            this.f18897a = i7;
            if (i7 < 0) {
                this.f18898b = Integer.MIN_VALUE;
                return this.f18901e.l((-i7) - 1);
            }
            b7 = bArr[i7];
        } while (b7 == 0);
        this.f18898b = i7;
        return b7;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        aj.d(this, consumer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18899c != 0;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return a();
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b7;
        int i7 = this.f18898b;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        as asVar = this.f18902f;
        int i8 = asVar.f18912d;
        if (i7 == i8) {
            asVar.f18911c = false;
            asVar.f18909a[i8] = 0;
        } else {
            int i9 = this.f18897a;
            if (i9 < 0) {
                asVar.k(this.f18901e.l((-i9) - 1));
                this.f18898b = -1;
                return;
            }
            byte[] bArr = asVar.f18909a;
            loop0: while (true) {
                int i10 = this.f18902f.f18910b & (i7 + 1);
                while (true) {
                    b7 = bArr[i10];
                    if (b7 != 0) {
                        as asVar2 = this.f18902f;
                        int iE = com.google.android.libraries.navigation.internal.aew.e.e(b7);
                        int i11 = asVar2.f18910b;
                        int i12 = iE & i11;
                        if (i7 > i10) {
                            if (i7 >= i12 && i12 > i10) {
                                break;
                            } else {
                                i10 = (i10 + 1) & i11;
                            }
                        } else if (i7 >= i12 || i12 > i10) {
                            break;
                        } else {
                            i10 = (i10 + 1) & i11;
                        }
                    } else {
                        break loop0;
                    }
                }
                if (i10 < i7) {
                    if (this.f18901e == null) {
                        this.f18901e = new p(null);
                    }
                    this.f18901e.c(bArr[i10]);
                }
                bArr[i7] = b7;
                i7 = i10;
            }
            bArr[i7] = 0;
        }
        this.f18902f.f18915g--;
        this.f18898b = -1;
    }
}
