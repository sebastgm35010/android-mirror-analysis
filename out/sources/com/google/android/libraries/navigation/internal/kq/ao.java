package com.google.android.libraries.navigation.internal.kq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.az;
import com.mapbox.search.result.SearchAddress;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ao extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<ao> CREATOR = new ap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f27722m = new String[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ks.y f27723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f27725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f27726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f27727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[][] f27728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ls.l[] f27729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f27730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.ks.w f27731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f27732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final com.google.android.libraries.navigation.internal.ks.j f27733k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aee.b f27734l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String[] f27735n;

    public ao(com.google.android.libraries.navigation.internal.ks.y yVar, com.google.android.libraries.navigation.internal.aee.b bVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, com.google.android.libraries.navigation.internal.ls.l[] lVarArr, boolean z6, String[] strArr2, int i7, com.google.android.libraries.navigation.internal.ks.j jVar) {
        this.f27723a = yVar;
        this.f27734l = bVar;
        this.f27724b = bArr;
        this.f27725c = iArr;
        this.f27726d = null;
        this.f27727e = iArr2;
        this.f27728f = null;
        this.f27729g = lVarArr;
        this.f27730h = true;
        this.f27735n = strArr2;
        this.f27732j = i7;
        this.f27733k = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ao) {
            ao aoVar = (ao) obj;
            if (az.a(this.f27723a, aoVar.f27723a) && Arrays.equals(this.f27724b, aoVar.f27724b) && Arrays.equals(this.f27725c, aoVar.f27725c) && Arrays.equals(this.f27726d, aoVar.f27726d) && az.a(this.f27734l, aoVar.f27734l) && Arrays.equals(this.f27727e, aoVar.f27727e) && Arrays.deepEquals(this.f27728f, aoVar.f27728f) && Arrays.equals(this.f27729g, aoVar.f27729g) && Arrays.equals(this.f27735n, aoVar.f27735n) && this.f27730h == aoVar.f27730h && az.a(this.f27731i, aoVar.f27731i) && this.f27732j == aoVar.f27732j && az.a(this.f27733k, aoVar.f27733k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f27723a, this.f27724b, this.f27725c, this.f27726d, this.f27734l, this.f27727e, this.f27728f, this.f27729g, Boolean.valueOf(this.f27730h), this.f27735n, this.f27731i, Integer.valueOf(this.f27732j), this.f27733k});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogEventParcelable[");
        sb.append(this.f27723a);
        sb.append(", LogEventBytes: ");
        byte[] bArr = this.f27724b;
        sb.append(bArr == null ? null : new String(bArr, StandardCharsets.UTF_8));
        sb.append(", TestCodes: ");
        sb.append(Arrays.toString(this.f27725c));
        sb.append(", MendelPackages: ");
        sb.append(Arrays.toString(this.f27726d));
        sb.append(", LogEvent: ");
        sb.append(this.f27734l);
        sb.append(", , ExperimentIDs: ");
        sb.append(Arrays.toString(this.f27727e));
        sb.append(", ExperimentTokens: ");
        sb.append(Arrays.deepToString(this.f27728f));
        sb.append(", ExperimentTokensParcelables: ");
        sb.append(Arrays.toString(this.f27729g));
        sb.append(", MendelPackagesToFilter: ");
        sb.append(Arrays.toString(this.f27735n));
        sb.append("AddPhenotypeExperimentTokens: ");
        sb.append(this.f27730h);
        sb.append(", LogVerifierResult: ");
        com.google.android.libraries.navigation.internal.ks.w wVar = this.f27731i;
        sb.append(wVar != null ? wVar.toString() : null);
        sb.append("EventCode: ");
        sb.append(this.f27732j);
        sb.append(SearchAddress.SEPARATOR);
        sb.append(this.f27733k);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 2, this.f27723a, i7);
        com.google.android.libraries.navigation.internal.la.d.k(parcel, 3, this.f27724b);
        com.google.android.libraries.navigation.internal.la.d.o(parcel, 4, this.f27725c);
        com.google.android.libraries.navigation.internal.la.d.s(parcel, 5, this.f27726d);
        com.google.android.libraries.navigation.internal.la.d.o(parcel, 6, this.f27727e);
        com.google.android.libraries.navigation.internal.la.d.l(parcel, 7, this.f27728f);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 8, this.f27730h);
        com.google.android.libraries.navigation.internal.la.d.u(parcel, 9, this.f27729g, i7);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 11, this.f27731i, i7);
        String[] strArr = this.f27735n;
        if (strArr == null) {
            strArr = f27722m;
        }
        com.google.android.libraries.navigation.internal.la.d.s(parcel, 12, strArr);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 13, this.f27732j);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 14, this.f27733k, i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public ao(com.google.android.libraries.navigation.internal.ks.y yVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z6, com.google.android.libraries.navigation.internal.ls.l[] lVarArr, com.google.android.libraries.navigation.internal.ks.w wVar, String[] strArr2, int i7, com.google.android.libraries.navigation.internal.ks.j jVar) {
        this.f27723a = yVar;
        this.f27724b = bArr;
        this.f27725c = iArr;
        this.f27726d = strArr;
        this.f27727e = iArr2;
        this.f27728f = bArr2;
        this.f27730h = z6;
        this.f27729g = lVarArr;
        this.f27731i = wVar;
        this.f27735n = strArr2;
        this.f27732j = i7;
        this.f27734l = null;
        this.f27733k = jVar;
    }
}
