package com.google.android.libraries.navigation.internal.qw;

import com.google.android.libraries.navigation.internal.za.p;
import com.mapbox.search.result.SearchAddress;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Comparable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f33898a = new a(-1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f33899b = a(new long[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f33900c;

    private a(long j7) {
        this.f33900c = j7;
    }

    public static a a(long... jArr) {
        long j7 = 0;
        for (int i7 = 0; i7 < jArr.length; i7 = 1) {
            j7 |= 1 << ((int) jArr[0]);
        }
        return new a(j7);
    }

    public final boolean b(long j7) {
        return ((1 << ((int) j7)) & this.f33900c) != 0;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return p.a(this.f33900c, ((a) obj).f33900c);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && ((a) obj).f33900c == this.f33900c;
    }

    public final int hashCode() {
        long j7 = this.f33900c;
        return (int) (j7 ^ (j7 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        boolean z6 = true;
        for (long j7 = 0; j7 <= 63; j7++) {
            if (b(j7)) {
                if (!z6) {
                    sb.append(SearchAddress.SEPARATOR);
                }
                sb.append(j7);
                z6 = false;
            }
        }
        sb.append("}");
        return sb.toString();
    }
}
