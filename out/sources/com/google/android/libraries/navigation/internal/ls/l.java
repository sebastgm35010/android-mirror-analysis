package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.google.android.libraries.navigation.internal.yc.ml;
import com.google.maps.android.BuildConfig;
import com.huawei.hms.framework.common.ContainerUtils;
import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends com.google.android.libraries.navigation.internal.la.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f28501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[][] f28502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[][] f28503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[][] f28504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[][] f28505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f28506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[][] f28507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f28508j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[][] f28509k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[][] f28499a = new byte[0][];
    public static final Parcelable.Creator<l> CREATOR = new m();

    public l(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6, int[] iArr2, byte[][] bArr7) {
        this.f28500b = str;
        this.f28501c = bArr;
        this.f28502d = bArr2;
        this.f28503e = bArr3;
        this.f28504f = bArr4;
        this.f28505g = bArr5;
        this.f28506h = iArr;
        this.f28507i = bArr6;
        this.f28508j = iArr2;
        this.f28509k = bArr7;
    }

    public static byte[][] a(List list, k kVar) {
        byte[][] bArrA;
        byte[][] bArrA2;
        Iterator it = list.iterator();
        int length = 0;
        while (it.hasNext()) {
            l lVar = (l) it.next();
            if (lVar != null && (bArrA2 = kVar.a(lVar)) != null) {
                length += bArrA2.length;
            }
        }
        byte[][] bArr = new byte[length][];
        Iterator it2 = list.iterator();
        int i7 = 0;
        while (it2.hasNext()) {
            l lVar2 = (l) it2.next();
            if (lVar2 != null && (bArrA = kVar.a(lVar2)) != null) {
                for (byte[] bArr2 : bArrA) {
                    if (bArr2 != null) {
                        bArr[i7] = bArr2;
                        i7++;
                    }
                }
            }
        }
        return bArr;
    }

    private static List b(int[] iArr) {
        if (iArr == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(iArr.length >> 1);
        for (int i7 = 0; i7 < iArr.length; i7 += 2) {
            arrayList.add(new u(iArr[i7], iArr[i7 + 1]));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private final Set c() {
        ArrayList arrayList = new ArrayList();
        byte[][] bArr = this.f28507i;
        if (bArr != null) {
            Collections.addAll(arrayList, bArr);
        }
        byte[] bArr2 = this.f28501c;
        if (bArr2 != null) {
            arrayList.add(bArr2);
        }
        return e((byte[][]) arrayList.toArray(new byte[0][]));
    }

    private static Set d(int[] iArr) {
        int length;
        if (iArr == null || (length = iArr.length) == 0) {
            return Collections.emptySet();
        }
        HashSet hashSetF = ml.f(length);
        for (int i7 : iArr) {
            hashSetF.add(Integer.valueOf(i7));
        }
        return hashSetF;
    }

    private static Set e(byte[][] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) == 0) {
            return Collections.emptySet();
        }
        HashSet hashSetF = ml.f(length);
        for (byte[] bArr2 : bArr) {
            ba.j(bArr2);
            hashSetF.add(Base64.encodeToString(bArr2, 3));
        }
        return hashSetF;
    }

    private static void f(StringBuilder sb, String str, byte[][] bArr) {
        sb.append(str);
        sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        if (bArr == null) {
            sb.append(BuildConfig.TRAVIS);
            return;
        }
        sb.append("(");
        boolean z6 = true;
        int i7 = 0;
        while (i7 < bArr.length) {
            byte[] bArr2 = bArr[i7];
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append("'");
            ba.j(bArr2);
            sb.append(Base64.encodeToString(bArr2, 3));
            sb.append("'");
            i7++;
            z6 = false;
        }
        sb.append(")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (ak.a(this.f28500b, lVar.f28500b) && ak.a(c(), lVar.c()) && ak.a(e(this.f28502d), e(lVar.f28502d)) && ak.a(e(this.f28503e), e(lVar.f28503e)) && ak.a(e(this.f28504f), e(lVar.f28504f)) && ak.a(e(this.f28505g), e(lVar.f28505g)) && ak.a(d(this.f28506h), d(lVar.f28506h)) && ak.a(b(this.f28508j), b(lVar.f28508j)) && ak.a(e(this.f28509k), e(lVar.f28509k))) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExperimentTokens");
        sb.append("(");
        String str = this.f28500b;
        sb.append(str == null ? BuildConfig.TRAVIS : com.google.android.libraries.navigation.internal.b.b.g(str, "'", "'"));
        sb.append(SearchAddress.SEPARATOR);
        byte[] bArr = this.f28501c;
        sb.append("direct=");
        sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        if (bArr == null) {
            sb.append(BuildConfig.TRAVIS);
        } else {
            sb.append("'");
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append("'");
        }
        sb.append(SearchAddress.SEPARATOR);
        f(sb, "GAIA=", this.f28502d);
        sb.append(SearchAddress.SEPARATOR);
        f(sb, "PSEUDO=", this.f28503e);
        sb.append(SearchAddress.SEPARATOR);
        f(sb, "ALWAYS=", this.f28504f);
        sb.append(SearchAddress.SEPARATOR);
        f(sb, "OTHER=", this.f28505g);
        sb.append(", weak=");
        sb.append(Arrays.toString(this.f28506h));
        sb.append(SearchAddress.SEPARATOR);
        f(sb, "directs=", this.f28507i);
        sb.append(", genDims=");
        sb.append(Arrays.toString(b(this.f28508j).toArray()));
        sb.append(SearchAddress.SEPARATOR);
        f(sb, "external=", this.f28509k);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 2, this.f28500b);
        com.google.android.libraries.navigation.internal.la.d.k(parcel, 3, this.f28501c);
        com.google.android.libraries.navigation.internal.la.d.l(parcel, 4, this.f28502d);
        com.google.android.libraries.navigation.internal.la.d.l(parcel, 5, this.f28503e);
        com.google.android.libraries.navigation.internal.la.d.l(parcel, 6, this.f28504f);
        com.google.android.libraries.navigation.internal.la.d.l(parcel, 7, this.f28505g);
        com.google.android.libraries.navigation.internal.la.d.o(parcel, 8, this.f28506h);
        com.google.android.libraries.navigation.internal.la.d.l(parcel, 9, this.f28507i);
        com.google.android.libraries.navigation.internal.la.d.o(parcel, 10, this.f28508j);
        com.google.android.libraries.navigation.internal.la.d.l(parcel, 11, this.f28509k);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
