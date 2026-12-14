package com.mapbox.search.internal.bindgen;

/* JADX INFO: loaded from: classes7.dex */
public enum QueryType {
    COUNTRY,
    REGION,
    POSTCODE,
    DISTRICT,
    PLACE,
    LOCALITY,
    NEIGHBORHOOD,
    STREET,
    ADDRESS,
    POI,
    CATEGORY,
    BRAND;

    private int getValue() {
        return ordinal();
    }
}
