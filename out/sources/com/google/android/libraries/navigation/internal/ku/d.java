package com.google.android.libraries.navigation.internal.ku;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.ay;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<d> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public final int f27866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f27867c;

    public d(String str, int i7, long j7) {
        this.f27865a = str;
        this.f27866b = i7;
        this.f27867c = j7;
    }

    public final long a() {
        long j7 = this.f27867c;
        return j7 == -1 ? this.f27866b : j7;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = this.f27865a;
            if (((str != null && str.equals(dVar.f27865a)) || (str == null && dVar.f27865a == null)) && a() == dVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f27865a, Long.valueOf(a())});
    }

    public final String toString() {
        ay ayVar = new ay(this);
        ayVar.a("name", this.f27865a);
        ayVar.a(WiseOpenHianalyticsData.UNION_VERSION, Long.valueOf(a()));
        return ayVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        String str = this.f27865a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 1, str);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, this.f27866b);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 3, a());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public d(String str, long j7) {
        this.f27865a = str;
        this.f27867c = j7;
        this.f27866b = -1;
    }
}
