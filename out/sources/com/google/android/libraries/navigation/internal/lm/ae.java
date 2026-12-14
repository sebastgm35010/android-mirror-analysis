package com.google.android.libraries.navigation.internal.lm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class ae extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<ae> CREATOR = new af();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28342d;

    public ae(int i7, int i8, long j7, long j8) {
        this.f28339a = i7;
        this.f28340b = i8;
        this.f28341c = j7;
        this.f28342d = j8;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof ae) {
            ae aeVar = (ae) obj;
            if (this.f28339a == aeVar.f28339a && this.f28340b == aeVar.f28340b && this.f28341c == aeVar.f28341c && this.f28342d == aeVar.f28342d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f28340b), Integer.valueOf(this.f28339a), Long.valueOf(this.f28342d), Long.valueOf(this.f28341c)});
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f28339a + " Cell status: " + this.f28340b + " elapsed time NS: " + this.f28342d + " system time ms: " + this.f28341c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, this.f28339a);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, this.f28340b);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 3, this.f28341c);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 4, this.f28342d);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
