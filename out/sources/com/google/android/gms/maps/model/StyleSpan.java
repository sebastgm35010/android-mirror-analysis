package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class StyleSpan extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<StyleSpan> CREATOR = new ab();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StrokeStyle f3583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f3584b;

    public StyleSpan(StrokeStyle strokeStyle) {
        this.f3583a = strokeStyle;
        this.f3584b = 1.0d;
    }

    public double getSegments() {
        return this.f3584b;
    }

    public StrokeStyle getStyle() {
        return this.f3583a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 2, getStyle(), i7);
        com.google.android.libraries.navigation.internal.la.d.f(parcel, 3, getSegments());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public StyleSpan(int i7) {
        this.f3583a = StrokeStyle.colorBuilder(i7).build();
        this.f3584b = 1.0d;
    }

    public StyleSpan(StrokeStyle strokeStyle, double d7) {
        if (d7 <= 0.0d) {
            throw new IllegalArgumentException("A style must be applied to some segments on a polyline.");
        }
        this.f3583a = strokeStyle;
        this.f3584b = d7;
    }

    public StyleSpan(int i7, double d7) {
        if (d7 > 0.0d) {
            this.f3583a = StrokeStyle.colorBuilder(i7).build();
            this.f3584b = d7;
            return;
        }
        throw new IllegalArgumentException("A style must be applied to some segments on a polyline.");
    }
}
