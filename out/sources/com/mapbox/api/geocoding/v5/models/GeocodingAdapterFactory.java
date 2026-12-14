package com.mapbox.api.geocoding.v5.models;

import com.google.gson.TypeAdapterFactory;

/* JADX INFO: loaded from: classes5.dex */
public abstract class GeocodingAdapterFactory implements TypeAdapterFactory {
    public static TypeAdapterFactory create() {
        return new AutoValueGson_GeocodingAdapterFactory();
    }
}
