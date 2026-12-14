package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes3.dex */
public final class FeatureStyle extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<FeatureStyle> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Integer f3481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Integer f3482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Float f3483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final Float f3484d;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f3485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f3486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Float f3487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Float f3488d;

        public FeatureStyle build() {
            return new FeatureStyle(this);
        }

        public Builder fillColor(int i7) {
            this.f3485a = Integer.valueOf(i7);
            return this;
        }

        public Builder pointRadius(float f7) {
            ba.b(f7 >= 0.0f, "Point radius cannot be negative.");
            ba.b(f7 <= 128.0f, "The max allowed pointRadius value is 128px.");
            this.f3488d = Float.valueOf(f7);
            return this;
        }

        public Builder strokeColor(int i7) {
            this.f3486b = Integer.valueOf(i7);
            return this;
        }

        public Builder strokeWidth(float f7) {
            ba.b(f7 >= 0.0f, "Stroke width cannot be negative.");
            this.f3487c = Float.valueOf(f7);
            return this;
        }
    }

    public FeatureStyle(Builder builder) {
        this.f3481a = builder.f3485a;
        this.f3482b = builder.f3486b;
        this.f3483c = builder.f3487c;
        this.f3484d = builder.f3488d;
    }

    public static Builder builder() {
        return new Builder();
    }

    @Nullable
    public Integer getFillColor() {
        return this.f3481a;
    }

    @Nullable
    public Float getPointRadius() {
        return this.f3484d;
    }

    @Nullable
    public Integer getStrokeColor() {
        return this.f3482b;
    }

    @Nullable
    public Float getStrokeWidth() {
        return this.f3483c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.p(parcel, 1, getFillColor());
        com.google.android.libraries.navigation.internal.la.d.p(parcel, 2, getStrokeColor());
        com.google.android.libraries.navigation.internal.la.d.m(parcel, 3, getStrokeWidth());
        com.google.android.libraries.navigation.internal.la.d.m(parcel, 4, getPointRadius());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public FeatureStyle(@Nullable Integer num, @Nullable Integer num2, @Nullable Float f7, @Nullable Float f8) {
        this.f3481a = num;
        this.f3482b = num2;
        this.f3483c = f7;
        this.f3484d = f8;
    }
}
