package com.mapbox.maps.loader;

import androidx.annotation.NonNull;
import androidx.startup.Initializer;
import com.mapbox.common.BaseMapboxInitializer;

/* JADX INFO: loaded from: classes6.dex */
public class MapboxMapsInitializer extends BaseMapboxInitializer<MapboxMaps> {
    @Override // com.mapbox.common.BaseMapboxInitializer
    @NonNull
    public Class<? extends Initializer<MapboxMaps>> getInitializerClass() {
        return MapboxMapsInitializerImpl.class;
    }
}
