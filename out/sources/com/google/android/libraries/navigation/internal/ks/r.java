package com.google.android.libraries.navigation.internal.ks;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<r> CREATOR = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27817c;

    public r(String str, int i7, int i8) {
        this.f27815a = str;
        this.f27816b = i7;
        this.f27817c = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Objects.equals(this.f27815a, rVar.f27815a) && this.f27816b == rVar.f27816b && this.f27817c == rVar.f27817c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f27815a, Integer.valueOf(this.f27816b), Integer.valueOf(this.f27817c)});
    }

    public final String toString() {
        return "LogErrorParcelable[LogSourceName: " + this.f27815a + ", ClearcutStatusCode: " + this.f27816b + ", ErrorCount: " + this.f27817c + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 1, this.f27815a);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, this.f27816b);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 3, this.f27817c);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
