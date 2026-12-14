package com.google.android.libraries.navigation.internal.za;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.mapbox.search.result.SearchAddress;
import java.io.Serializable;
import java.util.Arrays;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f42216a = new g(new long[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f42217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f42218c;

    public g(long[] jArr, int i7) {
        this.f42218c = jArr;
        this.f42217b = i7;
    }

    public final long a(int i7) {
        ar.p(i7, this.f42217b);
        return this.f42218c[i7];
    }

    public final boolean b() {
        return this.f42217b == 0;
    }

    public final long[] c() {
        return Arrays.copyOfRange(this.f42218c, 0, this.f42217b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f42217b != gVar.f42217b) {
            return false;
        }
        for (int i7 = 0; i7 < this.f42217b; i7++) {
            if (a(i7) != gVar.a(i7)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iA = 1;
        for (int i7 = 0; i7 < this.f42217b; i7++) {
            iA = (iA * 31) + k.a(this.f42218c[i7]);
        }
        return iA;
    }

    Object readResolve() {
        return b() ? f42216a : this;
    }

    public final String toString() {
        if (b()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(this.f42217b * 5);
        sb.append('[');
        sb.append(this.f42218c[0]);
        for (int i7 = 1; i7 < this.f42217b; i7++) {
            sb.append(SearchAddress.SEPARATOR);
            sb.append(this.f42218c[i7]);
        }
        sb.append(']');
        return sb.toString();
    }

    Object writeReplace() {
        return this.f42217b < this.f42218c.length ? new g(c()) : this;
    }

    public g(long[] jArr) {
        this(jArr, jArr.length);
    }
}
