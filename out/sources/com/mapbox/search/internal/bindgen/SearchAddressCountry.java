package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class SearchAddressCountry implements Serializable {

    @Nullable
    private final String countryCode;

    @Nullable
    private final String countryCodeAlpha3;

    @NonNull
    private final String name;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public SearchAddressCountry(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        this.name = str;
        this.countryCode = str2;
        this.countryCodeAlpha3 = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SearchAddressCountry searchAddressCountry = (SearchAddressCountry) obj;
        return Objects.equals(this.name, searchAddressCountry.name) && Objects.equals(this.countryCode, searchAddressCountry.countryCode) && Objects.equals(this.countryCodeAlpha3, searchAddressCountry.countryCodeAlpha3);
    }

    @Nullable
    public String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    public String getCountryCodeAlpha3() {
        return this.countryCodeAlpha3;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.countryCode, this.countryCodeAlpha3);
    }

    public String toString() {
        return "[name: " + RecordUtils.fieldToString(this.name) + ", countryCode: " + RecordUtils.fieldToString(this.countryCode) + ", countryCodeAlpha3: " + RecordUtils.fieldToString(this.countryCodeAlpha3) + "]";
    }
}
