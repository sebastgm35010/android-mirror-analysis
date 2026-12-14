package com.google.android.libraries.navigation.internal.za;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.mapbox.search.result.SearchAddress;
import java.io.Serializable;
import java.util.Arrays;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f42210a = new e(new int[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f42211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f42212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42213d;

    public e(int[] iArr, int i7, int i8) {
        this.f42211b = iArr;
        this.f42212c = 0;
        this.f42213d = i8;
    }

    public static d c(int i7) {
        ar.d(i7 >= 0, "Invalid initialCapacity: %s", i7);
        return new d(i7);
    }

    public static e d(int i7) {
        return new e(new int[]{i7});
    }

    public final int a(int i7) {
        ar.p(i7, b());
        return this.f42211b[i7];
    }

    public final int b() {
        return this.f42213d;
    }

    public final boolean e() {
        return this.f42213d == 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (b() != eVar.b()) {
            return false;
        }
        for (int i7 = 0; i7 < b(); i7++) {
            if (a(i7) != eVar.a(i7)) {
                return false;
            }
        }
        return true;
    }

    public final int[] f() {
        return Arrays.copyOfRange(this.f42211b, 0, this.f42213d);
    }

    public final int hashCode() {
        int i7 = 1;
        for (int i8 = 0; i8 < this.f42213d; i8++) {
            i7 = (i7 * 31) + this.f42211b[i8];
        }
        return i7;
    }

    Object readResolve() {
        return e() ? f42210a : this;
    }

    public final String toString() {
        if (e()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(b() * 5);
        sb.append('[');
        sb.append(this.f42211b[0]);
        for (int i7 = 1; i7 < this.f42213d; i7++) {
            sb.append(SearchAddress.SEPARATOR);
            sb.append(this.f42211b[i7]);
        }
        sb.append(']');
        return sb.toString();
    }

    Object writeReplace() {
        return this.f42213d < this.f42211b.length ? new e(f()) : this;
    }

    public e(int[] iArr) {
        this(iArr, 0, iArr.length);
    }
}
