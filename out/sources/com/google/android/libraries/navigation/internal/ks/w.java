package com.google.android.libraries.navigation.internal.ks;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<w> CREATOR = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27827a;

    public w(boolean z6) {
        this.f27827a = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && this.f27827a == ((w) obj).f27827a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f27827a)});
    }

    public final String toString() {
        return "LogVerifierResultParcelable[" + this.f27827a + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 1, this.f27827a);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
