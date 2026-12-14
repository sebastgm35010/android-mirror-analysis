package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.mapbox.search.result.SearchAddress;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends com.google.android.libraries.navigation.internal.la.a implements Comparable<o> {
    public static final Parcelable.Creator<o> CREATOR = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f28522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f28524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28526h;

    public o(String str, long j7, boolean z6, double d7, String str2, byte[] bArr, int i7, int i8) {
        this.f28519a = str;
        this.f28520b = j7;
        this.f28521c = z6;
        this.f28522d = d7;
        this.f28523e = str2;
        this.f28524f = bArr;
        this.f28525g = i7;
        this.f28526h = i8;
    }

    private static int b(int i7, int i8) {
        if (i7 < i8) {
            return -1;
        }
        return i7 != i8 ? 1 : 0;
    }

    final void a(StringBuilder sb) {
        sb.append("Flag(");
        sb.append(this.f28519a);
        sb.append(SearchAddress.SEPARATOR);
        int i7 = this.f28525g;
        if (i7 == 1) {
            sb.append(this.f28520b);
        } else if (i7 == 2) {
            sb.append(this.f28521c);
        } else if (i7 == 3) {
            sb.append(this.f28522d);
        } else if (i7 == 4) {
            sb.append("'");
            String str = this.f28523e;
            ba.j(str);
            sb.append(str);
            sb.append("'");
        } else {
            if (i7 != 5) {
                throw new AssertionError("Invalid type: " + this.f28519a + SearchAddress.SEPARATOR + i7);
            }
            sb.append("'");
            byte[] bArr = this.f28524f;
            ba.j(bArr);
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append("'");
        }
        sb.append(SearchAddress.SEPARATOR);
        sb.append(this.f28525g);
        sb.append(SearchAddress.SEPARATOR);
        sb.append(this.f28526h);
        sb.append(")");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0086, code lost:
    
        if (r0 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0092, code lost:
    
        if (r4 == r6) goto L20;
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* bridge */ /* synthetic */ int compareTo(com.google.android.libraries.navigation.internal.ls.o r9) {
        /*
            r8 = this;
            com.google.android.libraries.navigation.internal.ls.o r9 = (com.google.android.libraries.navigation.internal.ls.o) r9
            java.lang.String r0 = r9.f28519a
            java.lang.String r1 = r8.f28519a
            int r0 = r1.compareTo(r0)
            if (r0 == 0) goto Le
            goto L95
        Le:
            int r0 = r8.f28525g
            int r1 = r9.f28525g
            int r1 = b(r0, r1)
            if (r1 == 0) goto L1b
        L18:
            r0 = r1
            goto L95
        L1b:
            r1 = -1
            r2 = 0
            r3 = 1
            if (r0 == r3) goto L89
            r4 = 2
            if (r0 == r4) goto L7f
            r4 = 3
            if (r0 == r4) goto L76
            r4 = 4
            if (r0 == r4) goto L64
            r4 = 5
            if (r0 != r4) goto L58
            byte[] r0 = r8.f28524f
            byte[] r4 = r9.f28524f
            if (r0 != r4) goto L35
        L32:
            r0 = r2
            goto L95
        L35:
            if (r0 != 0) goto L38
            goto L18
        L38:
            if (r4 != 0) goto L3c
        L3a:
            r0 = r3
            goto L95
        L3c:
            byte[] r0 = r8.f28524f
            int r1 = r0.length
            byte[] r3 = r9.f28524f
            int r4 = r3.length
            int r5 = java.lang.Math.min(r1, r4)
            if (r2 >= r5) goto L53
            r0 = r0[r2]
            r1 = r3[r2]
            int r0 = r0 - r1
            if (r0 == 0) goto L50
            goto L95
        L50:
            int r2 = r2 + 1
            goto L3c
        L53:
            int r0 = b(r1, r4)
            goto L95
        L58:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            java.lang.String r1 = "Invalid enum value: "
            java.lang.String r0 = com.google.android.libraries.navigation.internal.b.b.b(r0, r1)
            r9.<init>(r0)
            throw r9
        L64:
            java.lang.String r0 = r8.f28523e
            java.lang.String r9 = r9.f28523e
            if (r0 != r9) goto L6b
            goto L32
        L6b:
            if (r0 != 0) goto L6e
            goto L18
        L6e:
            if (r9 != 0) goto L71
            goto L3a
        L71:
            int r0 = r0.compareTo(r9)
            goto L95
        L76:
            double r0 = r8.f28522d
            double r2 = r9.f28522d
            int r0 = java.lang.Double.compare(r0, r2)
            goto L95
        L7f:
            boolean r0 = r8.f28521c
            boolean r9 = r9.f28521c
            if (r0 != r9) goto L86
            goto L32
        L86:
            if (r0 == 0) goto L18
            goto L3a
        L89:
            long r4 = r8.f28520b
            long r6 = r9.f28520b
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 >= 0) goto L92
            goto L18
        L92:
            if (r9 != 0) goto L3a
            goto L32
        L95:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.ls.o.compareTo(java.lang.Object):int");
    }

    public final boolean equals(Object obj) {
        int i7;
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (ak.a(this.f28519a, oVar.f28519a) && (i7 = this.f28525g) == oVar.f28525g && this.f28526h == oVar.f28526h) {
                if (i7 != 1) {
                    if (i7 == 2) {
                        return this.f28521c == oVar.f28521c;
                    }
                    if (i7 == 3) {
                        return this.f28522d == oVar.f28522d;
                    }
                    if (i7 == 4) {
                        return ak.a(this.f28523e, oVar.f28523e);
                    }
                    if (i7 == 5) {
                        return Arrays.equals(this.f28524f, oVar.f28524f);
                    }
                    throw new AssertionError(com.google.android.libraries.navigation.internal.b.b.b(i7, "Invalid enum value: "));
                }
                if (this.f28520b == oVar.f28520b) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        a(sb);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        String str = this.f28519a;
        if (!p.b(str)) {
            com.google.android.libraries.navigation.internal.la.d.r(parcel, 2, str);
        }
        long j7 = this.f28520b;
        if (j7 != 0) {
            com.google.android.libraries.navigation.internal.la.d.i(parcel, 3, j7);
        }
        if (this.f28521c) {
            com.google.android.libraries.navigation.internal.la.d.d(parcel, 4, true);
        }
        double d7 = this.f28522d;
        if (d7 != 0.0d) {
            com.google.android.libraries.navigation.internal.la.d.f(parcel, 5, d7);
        }
        String str2 = this.f28523e;
        if (!p.b(str2)) {
            com.google.android.libraries.navigation.internal.la.d.r(parcel, 6, str2);
        }
        byte[] bArr = this.f28524f;
        if (!p.b(bArr)) {
            com.google.android.libraries.navigation.internal.la.d.k(parcel, 7, bArr);
        }
        int i8 = this.f28525g;
        if (!p.a(i8)) {
            com.google.android.libraries.navigation.internal.la.d.h(parcel, 8, i8);
        }
        int i9 = this.f28526h;
        if (!p.a(i9)) {
            com.google.android.libraries.navigation.internal.la.d.h(parcel, 9, i9);
        }
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
