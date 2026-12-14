package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class CircleOptions extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<CircleOptions> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f3464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f3465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f3466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f3469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private List f3472i;

    public CircleOptions() {
        this.f3464a = null;
        this.f3465b = 0.0d;
        this.f3466c = 10.0f;
        this.f3467d = ViewCompat.MEASURED_STATE_MASK;
        this.f3468e = 0;
        this.f3469f = 0.0f;
        this.f3470g = true;
        this.f3471h = false;
        this.f3472i = null;
    }

    public CircleOptions center(LatLng latLng) {
        this.f3464a = latLng;
        return this;
    }

    public CircleOptions clickable(boolean z6) {
        this.f3471h = z6;
        return this;
    }

    public CircleOptions fillColor(int i7) {
        this.f3468e = i7;
        return this;
    }

    public LatLng getCenter() {
        return this.f3464a;
    }

    public int getFillColor() {
        return this.f3468e;
    }

    public double getRadius() {
        return this.f3465b;
    }

    public int getStrokeColor() {
        return this.f3467d;
    }

    @Nullable
    public List<PatternItem> getStrokePattern() {
        return this.f3472i;
    }

    public float getStrokeWidth() {
        return this.f3466c;
    }

    public float getZIndex() {
        return this.f3469f;
    }

    public boolean isClickable() {
        return this.f3471h;
    }

    public boolean isVisible() {
        return this.f3470g;
    }

    public CircleOptions radius(double d7) {
        this.f3465b = d7;
        return this;
    }

    public CircleOptions strokeColor(int i7) {
        this.f3467d = i7;
        return this;
    }

    public CircleOptions strokePattern(@Nullable List<PatternItem> list) {
        this.f3472i = list;
        return this;
    }

    public CircleOptions strokeWidth(float f7) {
        this.f3466c = f7;
        return this;
    }

    public CircleOptions visible(boolean z6) {
        this.f3470g = z6;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 2, getCenter(), i7);
        com.google.android.libraries.navigation.internal.la.d.f(parcel, 3, getRadius());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 4, getStrokeWidth());
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 5, getStrokeColor());
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 6, getFillColor());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 7, getZIndex());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 8, isVisible());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 9, isClickable());
        com.google.android.libraries.navigation.internal.la.d.v(parcel, 10, getStrokePattern());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public CircleOptions zIndex(float f7) {
        this.f3469f = f7;
        return this;
    }

    public CircleOptions(LatLng latLng, double d7, float f7, int i7, int i8, float f8, boolean z6, boolean z7, @Nullable List list) {
        this.f3464a = latLng;
        this.f3465b = d7;
        this.f3466c = f7;
        this.f3467d = i7;
        this.f3468e = i8;
        this.f3469f = f8;
        this.f3470g = z6;
        this.f3471h = z7;
        this.f3472i = list;
    }
}
