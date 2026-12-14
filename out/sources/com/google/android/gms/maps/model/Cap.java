package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.az;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class Cap extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<Cap> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final BitmapDescriptor f3461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Float f3462c;

    protected Cap(int i7) {
        this(i7, null, null);
    }

    public static boolean b(int i7) {
        return i7 == 0 || i7 == 1 || i7 == 2 || i7 == 3;
    }

    final Cap a() {
        int i7 = this.f3460a;
        if (i7 == 0) {
            return new ButtCap();
        }
        if (i7 == 1) {
            return new SquareCap();
        }
        if (i7 != 2) {
            return i7 != 3 ? this : new CustomCap(this.f3461b, this.f3462c.floatValue());
        }
        return new RoundCap();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cap)) {
            return false;
        }
        Cap cap = (Cap) obj;
        return this.f3460a == cap.f3460a && az.a(this.f3461b, cap.f3461b) && az.a(this.f3462c, cap.f3462c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3460a), this.f3461b, this.f3462c});
    }

    public String toString() {
        return "[Cap: type=" + this.f3460a + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f3460a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, i8);
        BitmapDescriptor bitmapDescriptor = this.f3461b;
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 3, bitmapDescriptor == null ? null : bitmapDescriptor.f3454a.asBinder());
        com.google.android.libraries.navigation.internal.la.d.m(parcel, 4, this.f3462c);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public Cap(int i7, @Nullable BitmapDescriptor bitmapDescriptor, @Nullable Float f7) {
        boolean z6 = true;
        boolean z7 = f7 != null && f7.floatValue() > 0.0f;
        if (i7 == 3) {
            z6 = bitmapDescriptor != null && z7;
            i7 = 3;
        }
        ba.b(z6, String.format("Invalid Cap: type=%s bitmapDescriptor=%s bitmapRefWidth=%s", Integer.valueOf(i7), bitmapDescriptor, f7));
        this.f3460a = i7;
        this.f3461b = bitmapDescriptor;
        this.f3462c = f7;
    }

    protected Cap(@NonNull BitmapDescriptor bitmapDescriptor, float f7) {
        this(3, bitmapDescriptor, Float.valueOf(f7));
    }
}
