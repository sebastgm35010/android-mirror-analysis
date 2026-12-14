package com.google.android.libraries.navigation.internal.lm;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.az;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.google.android.libraries.navigation.internal.la.a implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f28343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f28344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    final Bundle f28347e;

    public b(List list, long j7, long j8, int i7, @Nullable Bundle bundle) {
        ba.b((list == null || list.isEmpty()) ? false : true, "Must have at least 1 detected activity");
        ba.b(j7 > 0 && j8 > 0, "Must set times");
        this.f28343a = list;
        this.f28344b = j7;
        this.f28345c = j8;
        this.f28346d = i7;
        this.f28347e = bundle;
    }

    private static boolean a(@Nullable Bundle bundle, @Nullable Bundle bundle2) {
        int length;
        if (bundle == null) {
            return bundle2 == null;
        }
        if (bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (obj instanceof Bundle) {
                if (!a(bundle.getBundle(str), bundle2.getBundle(str))) {
                    return false;
                }
            } else {
                if (obj.getClass().isArray()) {
                    if (obj2 != null && obj2.getClass().isArray() && (length = Array.getLength(obj)) == Array.getLength(obj2)) {
                        for (int i7 = 0; i7 < length; i7++) {
                            if (az.a(Array.get(obj, i7), Array.get(obj2, i7))) {
                            }
                        }
                    }
                    return false;
                }
                if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f28344b == bVar.f28344b && this.f28345c == bVar.f28345c && this.f28346d == bVar.f28346d && az.a(this.f28343a, bVar.f28343a) && a(this.f28347e, bVar.f28347e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f28344b), Long.valueOf(this.f28345c), Integer.valueOf(this.f28346d), this.f28343a, this.f28347e});
    }

    public final String toString() {
        return "ActivityRecognitionResult [probableActivities=" + String.valueOf(this.f28343a) + ", timeMillis=" + this.f28344b + ", elapsedRealtimeMillis=" + this.f28345c + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.v(parcel, 1, this.f28343a);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 2, this.f28344b);
        com.google.android.libraries.navigation.internal.la.d.i(parcel, 3, this.f28345c);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 4, this.f28346d);
        com.google.android.libraries.navigation.internal.la.d.j(parcel, 5, this.f28347e);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
