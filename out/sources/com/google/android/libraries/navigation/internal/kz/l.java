package com.google.android.libraries.navigation.internal.kz;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<l> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f28205b;

    public l(int i7, @Nullable String str) {
        this.f28204a = i7;
        this.f28205b = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return lVar.f28204a == this.f28204a && az.a(lVar.f28205b, this.f28205b);
    }

    public final int hashCode() {
        return this.f28204a;
    }

    public final String toString() {
        return this.f28204a + ":" + this.f28205b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, this.f28204a);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 2, this.f28205b);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
