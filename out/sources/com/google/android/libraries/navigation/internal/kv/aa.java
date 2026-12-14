package com.google.android.libraries.navigation.internal.kv;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes4.dex */
public final class aa extends com.google.android.libraries.navigation.internal.la.a implements Parcelable {
    public static final Parcelable.Creator<aa> CREATOR = new ab();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f27905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27906b;

    public aa(int i7, String str) {
        ba.i(str, "scopeUri must not be null or empty");
        this.f27905a = i7;
        this.f27906b = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof aa) {
            return this.f27906b.equals(((aa) obj).f27906b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f27906b.hashCode();
    }

    public final String toString() {
        return this.f27906b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, this.f27905a);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 2, this.f27906b);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public aa(String str) {
        this(1, str);
    }
}
