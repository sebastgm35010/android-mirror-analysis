package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<c> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a[] f28494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f28495e = new TreeMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f28497g;

    public c(String str, String str2, a[] aVarArr, boolean z6, byte[] bArr, long j7) {
        this.f28491a = str;
        this.f28493c = str2;
        this.f28494d = aVarArr;
        this.f28496f = z6;
        this.f28492b = bArr;
        this.f28497g = j7;
        for (a aVar : aVarArr) {
            this.f28495e.put(Integer.valueOf(aVar.f28473a), aVar);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (ak.a(this.f28491a, cVar.f28491a) && ak.a(this.f28493c, cVar.f28493c) && this.f28495e.equals(cVar.f28495e) && this.f28496f == cVar.f28496f && Arrays.equals(this.f28492b, cVar.f28492b) && this.f28497g == cVar.f28497g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f28491a, this.f28493c, this.f28495e, Boolean.valueOf(this.f28496f), this.f28492b, Long.valueOf(this.f28497g)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Configurations('");
        sb.append(this.f28491a);
        sb.append("', '");
        sb.append(this.f28493c);
        sb.append("', (");
        Iterator it = this.f28495e.values().iterator();
        while (it.hasNext()) {
            sb.append((a) it.next());
            sb.append(SearchAddress.SEPARATOR);
        }
        sb.append("), ");
        sb.append(this.f28496f);
        sb.append(SearchAddress.SEPARATOR);
        byte[] bArr = this.f28492b;
        sb.append(bArr == null ? BuildConfig.TRAVIS : Base64.encodeToString(bArr, 3));
        sb.append(SearchAddress.SEPARATOR);
        sb.append(this.f28497g);
        sb.append(')');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 2, this.f28491a);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 3, this.f28493c);
        com.google.android.libraries.navigation.internal.la.d.u(parcel, 4, this.f28494d, i7);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 5, this.f28496f);
        com.google.android.libraries.navigation.internal.la.d.k(parcel, 6, this.f28492b);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 7, this.f28497g);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
