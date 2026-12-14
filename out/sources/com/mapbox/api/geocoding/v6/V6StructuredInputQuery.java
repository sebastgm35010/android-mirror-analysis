package com.mapbox.api.geocoding.v6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.core.exceptions.ServicesException;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class V6StructuredInputQuery {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract Builder addressLine1(@NonNull String str);

        public abstract Builder addressNumber(@NonNull String str);

        abstract V6StructuredInputQuery autoBuild();

        public abstract Builder block(@NonNull String str);

        public V6StructuredInputQuery build() {
            V6StructuredInputQuery v6StructuredInputQueryAutoBuild = autoBuild();
            if (v6StructuredInputQueryAutoBuild.addressLine1() == null && v6StructuredInputQueryAutoBuild.addressNumber() == null && v6StructuredInputQueryAutoBuild.street() == null && v6StructuredInputQueryAutoBuild.block() == null && v6StructuredInputQueryAutoBuild.place() == null && v6StructuredInputQueryAutoBuild.region() == null && v6StructuredInputQueryAutoBuild.postcode() == null && v6StructuredInputQueryAutoBuild.locality() == null && v6StructuredInputQueryAutoBuild.neighborhood() == null) {
                throw new ServicesException("At least one component must be non null");
            }
            return v6StructuredInputQueryAutoBuild;
        }

        public abstract Builder locality(@NonNull String str);

        public abstract Builder neighborhood(@NonNull String str);

        public abstract Builder place(@NonNull String str);

        public abstract Builder postcode(@NonNull String str);

        public abstract Builder region(@NonNull String str);

        public abstract Builder street(@NonNull String str);
    }

    public static Builder builder() {
        return new AutoValue_V6StructuredInputQuery.Builder();
    }

    @Nullable
    @SerializedName("address_line1")
    abstract String addressLine1();

    @Nullable
    @SerializedName("address_number")
    abstract String addressNumber();

    @Nullable
    @SerializedName(V6FeatureType.BLOCK)
    abstract String block();

    @Nullable
    @SerializedName("locality")
    abstract String locality();

    @Nullable
    @SerializedName("neighborhood")
    abstract String neighborhood();

    @Nullable
    @SerializedName("place")
    abstract String place();

    @Nullable
    @SerializedName("postcode")
    abstract String postcode();

    @Nullable
    @SerializedName("region")
    abstract String region();

    @Nullable
    @SerializedName(V6FeatureType.STREET)
    abstract String street();
}
