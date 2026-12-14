package com.mapbox.api.geocoding.v6;

import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_V6StructuredInputQuery extends V6StructuredInputQuery {
    private final String addressLine1;
    private final String addressNumber;
    private final String block;
    private final String locality;
    private final String neighborhood;
    private final String place;
    private final String postcode;
    private final String region;
    private final String street;

    static final class Builder extends V6StructuredInputQuery.Builder {
        private String addressLine1;
        private String addressNumber;
        private String block;
        private String locality;
        private String neighborhood;
        private String place;
        private String postcode;
        private String region;
        private String street;

        Builder() {
        }

        @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery.Builder
        public V6StructuredInputQuery.Builder addressLine1(String str) {
            this.addressLine1 = str;
            return this;
        }

        @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery.Builder
        public V6StructuredInputQuery.Builder addressNumber(String str) {
            this.addressNumber = str;
            return this;
        }

        @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery.Builder
        V6StructuredInputQuery autoBuild() {
            return new AutoValue_V6StructuredInputQuery(this.addressLine1, this.addressNumber, this.street, this.block, this.place, this.region, this.postcode, this.locality, this.neighborhood);
        }

        @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery.Builder
        public V6StructuredInputQuery.Builder block(String str) {
            this.block = str;
            return this;
        }

        @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery.Builder
        public V6StructuredInputQuery.Builder locality(String str) {
            this.locality = str;
            return this;
        }

        @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery.Builder
        public V6StructuredInputQuery.Builder neighborhood(String str) {
            this.neighborhood = str;
            return this;
        }

        @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery.Builder
        public V6StructuredInputQuery.Builder place(String str) {
            this.place = str;
            return this;
        }

        @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery.Builder
        public V6StructuredInputQuery.Builder postcode(String str) {
            this.postcode = str;
            return this;
        }

        @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery.Builder
        public V6StructuredInputQuery.Builder region(String str) {
            this.region = str;
            return this;
        }

        @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery.Builder
        public V6StructuredInputQuery.Builder street(String str) {
            this.street = str;
            return this;
        }
    }

    @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery
    @Nullable
    @SerializedName("address_line1")
    String addressLine1() {
        return this.addressLine1;
    }

    @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery
    @Nullable
    @SerializedName("address_number")
    String addressNumber() {
        return this.addressNumber;
    }

    @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery
    @Nullable
    @SerializedName(V6FeatureType.BLOCK)
    String block() {
        return this.block;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof V6StructuredInputQuery)) {
            return false;
        }
        V6StructuredInputQuery v6StructuredInputQuery = (V6StructuredInputQuery) obj;
        String str = this.addressLine1;
        if (str != null ? str.equals(v6StructuredInputQuery.addressLine1()) : v6StructuredInputQuery.addressLine1() == null) {
            String str2 = this.addressNumber;
            if (str2 != null ? str2.equals(v6StructuredInputQuery.addressNumber()) : v6StructuredInputQuery.addressNumber() == null) {
                String str3 = this.street;
                if (str3 != null ? str3.equals(v6StructuredInputQuery.street()) : v6StructuredInputQuery.street() == null) {
                    String str4 = this.block;
                    if (str4 != null ? str4.equals(v6StructuredInputQuery.block()) : v6StructuredInputQuery.block() == null) {
                        String str5 = this.place;
                        if (str5 != null ? str5.equals(v6StructuredInputQuery.place()) : v6StructuredInputQuery.place() == null) {
                            String str6 = this.region;
                            if (str6 != null ? str6.equals(v6StructuredInputQuery.region()) : v6StructuredInputQuery.region() == null) {
                                String str7 = this.postcode;
                                if (str7 != null ? str7.equals(v6StructuredInputQuery.postcode()) : v6StructuredInputQuery.postcode() == null) {
                                    String str8 = this.locality;
                                    if (str8 != null ? str8.equals(v6StructuredInputQuery.locality()) : v6StructuredInputQuery.locality() == null) {
                                        String str9 = this.neighborhood;
                                        if (str9 == null) {
                                            if (v6StructuredInputQuery.neighborhood() == null) {
                                                return true;
                                            }
                                        } else if (str9.equals(v6StructuredInputQuery.neighborhood())) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.addressLine1;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.addressNumber;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.street;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.block;
        int iHashCode4 = (iHashCode3 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.place;
        int iHashCode5 = (iHashCode4 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.region;
        int iHashCode6 = (iHashCode5 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.postcode;
        int iHashCode7 = (iHashCode6 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.locality;
        int iHashCode8 = (iHashCode7 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.neighborhood;
        return iHashCode8 ^ (str9 != null ? str9.hashCode() : 0);
    }

    @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery
    @Nullable
    @SerializedName("locality")
    String locality() {
        return this.locality;
    }

    @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery
    @Nullable
    @SerializedName("neighborhood")
    String neighborhood() {
        return this.neighborhood;
    }

    @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery
    @Nullable
    @SerializedName("place")
    String place() {
        return this.place;
    }

    @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery
    @Nullable
    @SerializedName("postcode")
    String postcode() {
        return this.postcode;
    }

    @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery
    @Nullable
    @SerializedName("region")
    String region() {
        return this.region;
    }

    @Override // com.mapbox.api.geocoding.v6.V6StructuredInputQuery
    @Nullable
    @SerializedName(V6FeatureType.STREET)
    String street() {
        return this.street;
    }

    public String toString() {
        return "V6StructuredInputQuery{addressLine1=" + this.addressLine1 + ", addressNumber=" + this.addressNumber + ", street=" + this.street + ", block=" + this.block + ", place=" + this.place + ", region=" + this.region + ", postcode=" + this.postcode + ", locality=" + this.locality + ", neighborhood=" + this.neighborhood + "}";
    }

    private AutoValue_V6StructuredInputQuery(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this.addressLine1 = str;
        this.addressNumber = str2;
        this.street = str3;
        this.block = str4;
        this.place = str5;
        this.region = str6;
        this.postcode = str7;
        this.locality = str8;
        this.neighborhood = str9;
    }
}
