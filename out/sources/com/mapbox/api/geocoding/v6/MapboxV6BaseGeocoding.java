package com.mapbox.api.geocoding.v6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.core.MapboxService;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MapboxV6BaseGeocoding<T> extends MapboxService<T, V6GeocodingService> {

    public static abstract class BaseBuilder<T> {
        protected abstract T accessToken(@NonNull String str);

        public abstract T baseUrl(@NonNull String str);

        public abstract T clientAppName(@NonNull String str);

        public abstract T permanent(@NonNull Boolean bool);
    }

    protected MapboxV6BaseGeocoding() {
        super(V6GeocodingService.class);
    }

    @NonNull
    protected abstract String accessToken();

    @Override // com.mapbox.core.MapboxService
    @NonNull
    protected abstract String baseUrl();

    @Nullable
    protected abstract String clientAppName();

    @Nullable
    protected abstract Boolean permanent();
}
