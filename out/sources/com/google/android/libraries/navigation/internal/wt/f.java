package com.google.android.libraries.navigation.internal.wt;

import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f38915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f38916e;

    public f(long j7, String str, int i7, long j8, Object obj) {
        ar.a(((j7 > 0L ? 1 : (j7 == 0L ? 0 : -1)) == 0) == (str != null));
        this.f38912a = j7;
        this.f38913b = str;
        this.f38914c = i7;
        this.f38915d = j8;
        this.f38916e = obj;
    }

    public final Object a() {
        int i7 = this.f38914c;
        if (i7 == 0) {
            return Boolean.FALSE;
        }
        if (i7 == 1) {
            return Boolean.TRUE;
        }
        if (i7 == 2) {
            return Long.valueOf(this.f38915d);
        }
        if (i7 == 3) {
            return Double.valueOf(Double.longBitsToDouble(this.f38915d));
        }
        if (i7 == 4) {
            ar.q(this.f38916e);
            return this.f38916e;
        }
        if (i7 != 5) {
            throw new AssertionError("Impossible, this was validated when parsed or created");
        }
        ar.q(this.f38916e);
        Object obj = this.f38916e;
        return obj instanceof byte[] ? (byte[]) obj : ((x) obj).B();
    }

    public final String b() {
        String str = this.f38913b;
        return str != null ? str : Long.toString(this.f38912a);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        f fVar = (f) obj;
        long j7 = fVar.f38912a;
        long j8 = this.f38912a;
        int iCompare = Long.compare(j8, j7);
        if (iCompare != 0) {
            return iCompare;
        }
        if (j8 != 0) {
            return 0;
        }
        String str = this.f38913b;
        ar.q(str);
        String str2 = fVar.f38913b;
        ar.q(str2);
        return str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f38912a == fVar.f38912a && Objects.equals(this.f38913b, fVar.f38913b);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f38912a), this.f38913b);
    }

    public final String toString() {
        return b() + ":" + String.valueOf(a());
    }
}
