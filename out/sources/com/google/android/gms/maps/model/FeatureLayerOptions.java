package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.google.android.libraries.navigation.internal.yc.fu;

/* JADX INFO: loaded from: classes3.dex */
public final class FeatureLayerOptions extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<FeatureLayerOptions> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fu f3476a = fu.s(FeatureType.ADMINISTRATIVE_AREA_LEVEL_1, FeatureType.ADMINISTRATIVE_AREA_LEVEL_2, FeatureType.COUNTRY, FeatureType.LOCALITY, FeatureType.POSTAL_CODE, FeatureType.SCHOOL_DISTRICT, FeatureType.DATASET);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @FeatureType
    private final String f3477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3478c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3480b;

        public FeatureLayerOptions build() {
            String str = this.f3479a;
            if (str == null) {
                throw new IllegalArgumentException("FeatureType must be specified.");
            }
            if (str.equals(FeatureType.DATASET) && this.f3480b == null) {
                throw new IllegalArgumentException("A datasetId must be specified for DATASET feature layers.");
            }
            return new FeatureLayerOptions(this);
        }

        public Builder datasetId(String str) {
            this.f3480b = str;
            return this;
        }

        public Builder featureType(@FeatureType String str) {
            ba.b(FeatureLayerOptions.f3476a.contains(str), "Invalid FeatureType value");
            this.f3479a = str;
            return this;
        }
    }

    public FeatureLayerOptions(Builder builder) {
        this.f3477b = builder.f3479a;
        this.f3478c = builder.f3480b;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getDatasetId() {
        return this.f3478c;
    }

    @FeatureType
    public String getFeatureType() {
        return this.f3477b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 1, getFeatureType());
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 2, getDatasetId());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public FeatureLayerOptions(@FeatureType String str, String str2) {
        this.f3477b = str;
        this.f3478c = str2;
    }
}
