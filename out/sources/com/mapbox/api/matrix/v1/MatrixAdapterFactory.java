package com.mapbox.api.matrix.v1;

import com.google.gson.TypeAdapterFactory;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MatrixAdapterFactory implements TypeAdapterFactory {
    public static TypeAdapterFactory create() {
        return new AutoValueGson_MatrixAdapterFactory();
    }
}
