package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class FollowMyLocationOptions extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<FollowMyLocationOptions> CREATOR = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Float f3489a;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Float f3490a;

        public FollowMyLocationOptions build() {
            return new FollowMyLocationOptions(this);
        }

        public Builder setZoomLevel(float f7) {
            if (f7 < 2.0f || f7 > 21.0f) {
                throw new IllegalArgumentException("Zoom level should be between 2.0 and 21.0.");
            }
            this.f3490a = Float.valueOf(f7);
            return this;
        }
    }

    public FollowMyLocationOptions(Builder builder) {
        this.f3489a = builder.f3490a;
    }

    public static Builder builder() {
        return new Builder();
    }

    @Nullable
    public Float getZoomLevel() {
        return this.f3489a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.m(parcel, 1, getZoomLevel());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public FollowMyLocationOptions(@Nullable Float f7) {
        this.f3489a = f7;
    }
}
