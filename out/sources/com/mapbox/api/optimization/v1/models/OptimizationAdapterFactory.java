package com.mapbox.api.optimization.v1.models;

import com.google.gson.TypeAdapterFactory;

/* JADX INFO: loaded from: classes5.dex */
public abstract class OptimizationAdapterFactory implements TypeAdapterFactory {
    public static TypeAdapterFactory create() {
        return new AutoValueGson_OptimizationAdapterFactory();
    }
}
