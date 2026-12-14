package com.google.android.libraries.navigation.internal.ks;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.kz.az;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<y> CREATOR = new z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f27832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f27834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f27835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f27836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f27837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f27838k;

    public y(String str, int i7, int i8, String str2, boolean z6, String str3, boolean z7, int i9, Integer num, boolean z8, int i10) {
        this.f27828a = str;
        this.f27829b = i7;
        this.f27830c = i8;
        this.f27831d = str2;
        this.f27832e = z6;
        this.f27833f = str3;
        this.f27834g = z7;
        this.f27835h = i9;
        this.f27836i = num;
        this.f27837j = z8;
        this.f27838k = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (az.a(this.f27828a, yVar.f27828a) && this.f27829b == yVar.f27829b && this.f27830c == yVar.f27830c && az.a(this.f27833f, yVar.f27833f) && az.a(this.f27831d, yVar.f27831d) && this.f27832e == yVar.f27832e && this.f27834g == yVar.f27834g && this.f27835h == yVar.f27835h && az.a(this.f27836i, yVar.f27836i) && this.f27837j == yVar.f27837j && this.f27838k == yVar.f27838k) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f27828a, Integer.valueOf(this.f27829b), Integer.valueOf(this.f27830c), this.f27833f, this.f27831d, Boolean.valueOf(this.f27832e), Boolean.valueOf(this.f27834g), Integer.valueOf(this.f27835h), this.f27836i, Boolean.valueOf(this.f27837j), Integer.valueOf(this.f27838k)});
    }

    public final String toString() {
        return "PlayLoggerContext[package=" + this.f27828a + ",packageVersionCode=" + this.f27829b + ",logSource=" + this.f27830c + ",logSourceName=" + this.f27833f + ",uploadAccount=" + this.f27831d + ",logAndroidId=" + this.f27832e + ",isAnonymous=" + this.f27834g + ",qosTier=" + this.f27835h + ",appMobilespecId=" + this.f27836i + ",scrubMccMnc=" + this.f27837j + "piiLevelset=" + this.f27838k + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 2, this.f27828a);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 3, this.f27829b);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 4, this.f27830c);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 5, this.f27831d);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 7, this.f27832e);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 8, this.f27833f);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 9, this.f27834g);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 10, this.f27835h);
        com.google.android.libraries.navigation.internal.la.d.p(parcel, 11, this.f27836i);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 12, this.f27837j);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 13, this.f27838k);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
