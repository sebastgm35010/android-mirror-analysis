package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.android.libraries.navigation.internal.la.a implements Comparable<a> {
    public static final Parcelable.Creator<a> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o[] f28474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f28475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f28476d = new TreeMap();

    public a(int i7, o[] oVarArr, String[] strArr) {
        this.f28473a = i7;
        this.f28474b = oVarArr;
        for (o oVar : oVarArr) {
            this.f28476d.put(oVar.f28519a, oVar);
        }
        this.f28475c = strArr;
        if (strArr != null) {
            Arrays.sort(strArr);
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(a aVar) {
        return this.f28473a - aVar.f28473a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f28473a == aVar.f28473a && ak.a(this.f28476d, aVar.f28476d) && Arrays.equals(this.f28475c, aVar.f28475c)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Configuration(");
        sb.append(this.f28473a);
        sb.append(", (");
        Iterator it = this.f28476d.values().iterator();
        while (it.hasNext()) {
            sb.append((o) it.next());
            sb.append(SearchAddress.SEPARATOR);
        }
        sb.append("), (");
        String[] strArr = this.f28475c;
        if (strArr != null) {
            for (String str : strArr) {
                sb.append(str);
                sb.append(SearchAddress.SEPARATOR);
            }
        } else {
            sb.append(BuildConfig.TRAVIS);
        }
        sb.append("))");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, this.f28473a);
        com.google.android.libraries.navigation.internal.la.d.u(parcel, 3, this.f28474b, i7);
        com.google.android.libraries.navigation.internal.la.d.s(parcel, 4, this.f28475c);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
