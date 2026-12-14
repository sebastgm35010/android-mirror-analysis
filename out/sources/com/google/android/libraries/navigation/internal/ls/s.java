package com.google.android.libraries.navigation.internal.ls;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.search.result.SearchAddress;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<s> CREATOR = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f28531a;

    public s(List list) {
        this.f28531a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return this.f28531a.equals(((s) obj).f28531a);
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlagOverrides(");
        boolean z6 = true;
        for (q qVar : this.f28531a) {
            if (!z6) {
                sb.append(SearchAddress.SEPARATOR);
            }
            qVar.a(sb);
            z6 = false;
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.v(parcel, 2, this.f28531a);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
