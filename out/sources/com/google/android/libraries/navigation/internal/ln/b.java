package com.google.android.libraries.navigation.internal.ln;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.kz.az;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class b extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.lm.j f28433a = new com.google.android.libraries.navigation.internal.lm.i().a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.lm.j f28434b;

    public b(com.google.android.libraries.navigation.internal.lm.j jVar) {
        this.f28434b = jVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return az.a(this.f28434b, ((b) obj).f28434b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f28434b.hashCode();
    }

    public final String toString() {
        return this.f28434b.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 1, this.f28434b, i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
