package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.afa.ey;
import com.google.android.libraries.navigation.internal.ow.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ba f32492a = new ba(-1, -1, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ba f32493b = new ba(-1, 0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f32494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32496e;

    public ba(long j7, int i7, int i8) {
        this.f32494c = j7;
        this.f32495d = i7;
        this.f32496e = i8;
    }

    public static long a(long j7, bb bbVar, ey eyVar) {
        return (bbVar == null || eyVar == null || eyVar.isEmpty()) ? j7 : bbVar.f32497a.a(j7, eyVar);
    }

    public final ai b(bc bcVar, int i7) {
        bn bnVar;
        bn bnVar2;
        if (this.f32496e != 0) {
            synchronized (((dk) bcVar).f30604b) {
                bnVar2 = ((dk) bcVar).f30604b;
            }
            return bnVar2.e(i7);
        }
        if (this.f32494c == -1) {
            int i8 = this.f32495d;
            return i8 != -1 ? bcVar.k(i8).f(i7) : ai.f32375c;
        }
        synchronized (((dk) bcVar).f30604b) {
            bnVar = ((dk) bcVar).f30604b;
        }
        return bnVar.f(i7);
    }

    public final bn c(bp bpVar) {
        return d(bpVar, null, null);
    }

    public final bn d(bp bpVar, bb bbVar, ey eyVar) {
        if (bpVar == null) {
            return bn.f32553a;
        }
        int i7 = this.f32496e;
        if (i7 != 0) {
            return bpVar.b(i7);
        }
        long j7 = this.f32494c;
        if (j7 != -1) {
            return bpVar.c(a(j7, bbVar, eyVar));
        }
        int i8 = this.f32495d;
        return i8 != -1 ? bpVar.c(i8) : bn.f32553a;
    }

    public final boolean e() {
        return (this.f32494c == -1 && this.f32496e == 0) ? false : true;
    }

    public final boolean equals(Object obj) {
        ba baVar;
        return (obj instanceof ba) && (baVar = (ba) obj) != null && this.f32494c == baVar.f32494c && this.f32495d == baVar.f32495d;
    }

    public final boolean f() {
        return this.f32494c == -1 && this.f32495d == -1 && this.f32496e == 0;
    }

    public final int hashCode() {
        return ((((int) this.f32494c) + 31) * 31) + this.f32495d;
    }
}
