package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<q> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f28529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f28530d;

    public q(String str, String str2, o oVar, boolean z6) {
        this.f28527a = str;
        this.f28528b = str2;
        this.f28529c = oVar;
        this.f28530d = z6;
    }

    final void a(StringBuilder sb) {
        sb.append("FlagOverride(");
        sb.append(this.f28527a);
        sb.append(SearchAddress.SEPARATOR);
        sb.append(this.f28528b);
        sb.append(SearchAddress.SEPARATOR);
        this.f28529c.a(sb);
        sb.append(SearchAddress.SEPARATOR);
        sb.append(this.f28530d);
        sb.append(")");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return ak.a(this.f28527a, qVar.f28527a) && ak.a(this.f28528b, qVar.f28528b) && ak.a(this.f28529c, qVar.f28529c) && this.f28530d == qVar.f28530d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        a(sb);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 2, this.f28527a);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 3, this.f28528b);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 4, this.f28529c, i7);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 5, this.f28530d);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
