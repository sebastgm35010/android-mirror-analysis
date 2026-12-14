package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class StrokeStyle extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<StrokeStyle> CREATOR = new aa();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f3576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final StampStyle f3577e;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f3581d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private StampStyle f3582e;

        public Builder() {
        }

        public Builder(@NonNull StrokeStyle strokeStyle) {
            this.f3578a = strokeStyle.f3573a;
            Pair pairA = strokeStyle.a();
            this.f3579b = ((Integer) pairA.first).intValue();
            this.f3580c = ((Integer) pairA.second).intValue();
            this.f3581d = strokeStyle.isVisible();
            this.f3582e = strokeStyle.getStamp();
        }

        public final Pair a() {
            return new Pair(Integer.valueOf(this.f3579b), Integer.valueOf(this.f3580c));
        }

        public final void b(int i7) {
            this.f3579b = i7;
            this.f3580c = i7;
        }

        public StrokeStyle build() {
            return new StrokeStyle(this.f3578a, this.f3579b, this.f3580c, this.f3581d, this.f3582e);
        }

        public Builder stamp(StampStyle stampStyle) {
            this.f3582e = stampStyle;
            return this;
        }
    }

    public StrokeStyle(float f7, int i7, int i8, boolean z6, @Nullable StampStyle stampStyle) {
        this.f3573a = f7;
        this.f3574b = i7;
        this.f3575c = i8;
        this.f3576d = z6;
        this.f3577e = stampStyle;
    }

    public static Builder colorBuilder(int i7) {
        Builder builder = new Builder();
        builder.b(i7);
        return builder;
    }

    public static Builder gradientBuilder(int i7, int i8) {
        Builder builder = new Builder();
        builder.f3579b = i7;
        builder.f3580c = i8;
        return builder;
    }

    public static Builder transparentColorBuilder() {
        Builder builder = new Builder();
        builder.b(0);
        return builder;
    }

    public final Pair a() {
        return new Pair(Integer.valueOf(this.f3574b), Integer.valueOf(this.f3575c));
    }

    @Nullable
    public StampStyle getStamp() {
        return this.f3577e;
    }

    public boolean isVisible() {
        return this.f3576d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        float f7 = this.f3573a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 2, f7);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 3, this.f3574b);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 4, this.f3575c);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 5, isVisible());
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 6, getStamp(), i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
