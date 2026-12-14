package com.google.android.libraries.navigation.internal.aex;

import java.util.Comparator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ar implements bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f18903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f18904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f18905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f18906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f18907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ as f18908f;

    public ar(as asVar) {
        this.f18908f = asVar;
        this.f18903a = 0;
        this.f18904b = asVar.f18912d;
        this.f18905c = 0;
        this.f18906d = asVar.f18911c;
        this.f18907e = false;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.bd
    /* JADX INFO: renamed from: aK */
    public final /* bridge */ /* synthetic */ bd trySplit() {
        throw null;
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ar trySplit() {
        int i7;
        int i8 = this.f18904b;
        int i9 = this.f18903a;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        ar arVar = new ar(this.f18908f, i9, i10, this.f18906d);
        this.f18903a = i10;
        this.f18906d = false;
        this.f18907e = true;
        return arVar;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f18907e ? 257 : 321;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.bd
    public final /* synthetic */ y d() {
        return bc.d();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        if (!this.f18907e) {
            return this.f18908f.f18915g - this.f18905c;
        }
        as asVar = this.f18908f;
        return Math.min(asVar.f18915g - this.f18905c, ((long) ((((double) asVar.l()) / ((double) this.f18908f.f18912d)) * ((double) (this.f18904b - this.f18903a)))) + (this.f18906d ? 1L : 0L));
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        bc.b(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        return d();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return bc.c(this, consumer);
    }

    public ar(as asVar, int i7, int i8, boolean z6) {
        this.f18908f = asVar;
        this.f18905c = 0;
        this.f18903a = i7;
        this.f18904b = i8;
        this.f18906d = z6;
        this.f18907e = true;
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        as asVar = this.f18908f;
        ah ahVar = (ah) obj;
        byte[] bArr = asVar.f18909a;
        if (this.f18906d) {
            this.f18906d = false;
            ahVar.c(bArr[asVar.f18912d]);
            this.f18905c++;
        }
        while (true) {
            int i7 = this.f18903a;
            if (i7 >= this.f18904b) {
                return;
            }
            byte b7 = bArr[i7];
            if (b7 != 0) {
                ahVar.c(b7);
                this.f18905c++;
            }
            this.f18903a++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        ah ahVar = (ah) obj;
        if (this.f18906d) {
            this.f18906d = false;
            this.f18905c++;
            as asVar = this.f18908f;
            ahVar.c(asVar.f18909a[asVar.f18912d]);
        } else {
            byte[] bArr = this.f18908f.f18909a;
            while (true) {
                int i7 = this.f18903a;
                if (i7 >= this.f18904b) {
                    return false;
                }
                int i8 = i7 + 1;
                byte b7 = bArr[i7];
                if (b7 != 0) {
                    this.f18905c++;
                    this.f18903a = i8;
                    ahVar.c(b7);
                } else {
                    this.f18903a = i8;
                }
            }
        }
        return true;
    }
}
